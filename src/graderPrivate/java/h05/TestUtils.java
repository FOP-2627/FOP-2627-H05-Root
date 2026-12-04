package h05;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.tudalgo.algoutils.tutor.general.SpoonUtils;
import org.tudalgo.algoutils.tutor.general.match.MatchingUtils;
import org.tudalgo.algoutils.tutor.general.reflections.BasicPackageLink;
import org.tudalgo.algoutils.tutor.general.reflections.PackageLink;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;
import spoon.reflect.code.CtConstructorCall;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.declaration.CtField;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtType;
import spoon.reflect.factory.Factory;
import spoon.reflect.reference.CtTypeReference;
import spoon.reflect.visitor.filter.TypeFilter;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public final class TestUtils {

    private static Factory SPOON_FACTORY;
    private static final Map<Class<?>, CtTypeReference<?>> SPOON_TYPE_CACHE = new HashMap<>();
    private static final PackageLink H05_PACKAGE_LINK = BasicPackageLink.of("h05", true);
    private static final Map<String, TypeLink> TYPE_LINKS = new HashMap<>();

    public static final double MIN_SIMILARITY = 0.80;

    private TestUtils() {}

    /**
     * Resolves the candidate whose name matches the expected one, preferring an exact match and
     * otherwise falling back to the most similar name.
     *
     * <p>The fallback keeps a single typo in a student-chosen identifier from failing every
     * criterion that refers to it.</p>
     *
     * @return the matching candidate or null if no candidate is similar enough
     */
    private static <T> T resolveByName(Collection<? extends T> candidates, Function<? super T, String> nameOf,
                                       String expectedName) {
        for (T candidate : candidates) {
            if (expectedName.equals(nameOf.apply(candidate))) {
                return candidate;
            }
        }
        T mostSimilar = null;
        double highestSimilarity = 0;
        for (T candidate : candidates) {
            double similarity = MatchingUtils.similarity(expectedName, nameOf.apply(candidate));
            if (similarity > highestSimilarity) {
                highestSimilarity = similarity;
                mostSimilar = candidate;
            }
        }
        return highestSimilarity >= MIN_SIMILARITY ? mostSimilar : null;
    }

    /**
     * Returns the method declared by the given class, tolerating a typo in its name.
     *
     * @return the method or null if the class declares no such method
     */
    public static Method findDeclaredMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        return resolveByName(candidates(clazz.getDeclaredMethods(), parameterTypes), Method::getName, methodName);
    }

    /**
     * Returns the public method of the given class, inherited ones included, tolerating a typo in its name.
     *
     * @return the method or null if the class has no such method
     */
    public static Method findMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        return resolveByName(candidates(clazz.getMethods(), parameterTypes), Method::getName, methodName);
    }

    /**
     * Returns the field declared by the given class, tolerating a typo in its name.
     *
     * @return the field or null if the class declares no such field
     */
    public static Field findDeclaredField(Class<?> clazz, String fieldName) {
        return resolveByName(candidates(clazz.getDeclaredFields()), Field::getName, fieldName);
    }

    /**
     * Returns the method declared by the given class, failing the test if it does not exist.
     *
     * <p>Replaces {@link Class#getDeclaredMethod} so that a typo in the name does not fail the test.</p>
     */
    public static Method getDeclaredMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        Method method = findDeclaredMethod(clazz, methodName, parameterTypes);
        assertNotNull(method, () -> "Method %s(%s) does not exist".formatted(methodName, describe(parameterTypes)));
        return method;
    }

    /**
     * Returns the public method of the given class, failing the test if it does not exist.
     *
     * <p>Replaces {@link Class#getMethod} so that a typo in the name does not fail the test.</p>
     */
    public static Method getMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        Method method = findMethod(clazz, methodName, parameterTypes);
        assertNotNull(method, () -> "Method %s(%s) does not exist".formatted(methodName, describe(parameterTypes)));
        return method;
    }

    /**
     * Returns the field declared by the given class, failing the test if it does not exist.
     *
     * <p>Replaces {@link Class#getDeclaredField} so that a typo in the name does not fail the test.</p>
     */
    public static Field getDeclaredField(Class<?> clazz, String fieldName) {
        Field field = findDeclaredField(clazz, fieldName);
        assertNotNull(field, () -> "Das Attribut %s.%s wurde nicht gefunden.".formatted(clazz.getSimpleName(), fieldName));
        return field;
    }

    private static List<Method> candidates(Method[] methods, Class<?>[] parameterTypes) {
        return Arrays.stream(methods)
            .filter(method -> !method.isSynthetic())
            .filter(method -> Arrays.equals(method.getParameterTypes(), parameterTypes))
            .toList();
    }

    private static List<Field> candidates(Field[] fields) {
        return Arrays.stream(fields)
            .filter(field -> !field.isSynthetic())
            .toList();
    }

    private static String describe(Class<?>[] types) {
        return Arrays.stream(types).map(Class::getName).collect(Collectors.joining(", "));
    }

    public static TypeLink typeLookup(String name) {
        TypeLink typeLink = TYPE_LINKS.computeIfAbsent(name, TestUtils::getTypeLink);
        assertNotNull(typeLink, "Could not find type " + name);
        return typeLink;
    }

    public static CtType<?> getSpoonType(Class<?> clazz) {
        return getSpoonTypeRef(clazz).getTypeDeclaration();
    }

    public static CtMethod<?> getSpoonMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        CtType<?> ctType = getSpoonType(clazz);
        CtTypeReference<?>[] parameterTypeRefs = Arrays.stream(parameterTypes)
            .map(TestUtils::getSpoonTypeRef)
            .toArray(CtTypeReference[]::new);
        CtMethod<?> ctMethod = null;
        try {
            ctMethod = ctType.getMethod(methodName, parameterTypeRefs);
        } catch (NoSuchElementException ignored) {
            // Some Spoon versions throw here for non-public/protected methods instead of returning null.
        }
        if (ctMethod == null) {
            List<CtMethod<?>> withMatchingParameters = ctType.getMethods()
                .stream()
                .filter(method -> method.getParameters().size() == parameterTypeRefs.length)
                .filter(method -> {
                    for (int i = 0; i < parameterTypeRefs.length; i++) {
                        if (!Objects.equals(
                            method.getParameters().get(i).getType().getQualifiedName(),
                            parameterTypeRefs[i].getQualifiedName()
                        )) {
                            return false;
                        }
                    }
                    return true;
                })
                .collect(Collectors.toList());
            ctMethod = resolveByName(withMatchingParameters, CtMethod::getSimpleName, methodName);
        }
        assertNotNull(ctMethod, () -> "Die Methode %s.%s wurde nicht gefunden.".formatted(clazz.getSimpleName(), methodName));
        return ctMethod;
    }

    public static CtField<?> getSpoonField(Class<?> clazz, String fieldName) {
        CtType<?> ctType = getSpoonType(clazz);
        CtField<?> field = ctType.getField(fieldName);
        if (field == null) {
            field = resolveByName(ctType.getFields(), CtField::getSimpleName, fieldName);
        }
        assertNotNull(field, () -> "Das Attribut %s.%s wurde nicht gefunden.".formatted(clazz.getSimpleName(), fieldName));
        return field;
    }

    public static void assertClassIsConcrete(Class<?> clazz) {
        assertFalse(clazz.isInterface(), () -> clazz.getSimpleName() + " darf kein Interface sein.");
        assertFalse(Modifier.isAbstract(clazz.getModifiers()), () -> clazz.getSimpleName() + " darf nicht abstrakt sein.");
    }

    public static Method assertDeclaresMethod(Class<?> clazz, String methodName, Class<?> returnType, Class<?>... parameterTypes) {
        Method method = getDeclaredMethod(clazz, methodName, parameterTypes);
        assertEquals(returnType, method.getReturnType(), () -> methodName + " hat den falschen Rückgabetyp.");
        return method;
    }

    public static void assertHasInstanceOfWithCastOrPattern(CtMethod<?> method, Class<?> checkedType) {
        String simpleName = checkedType.getSimpleName();
        assertTrue(normalized(method).contains("instanceof " + simpleName),
            () -> method.getSimpleName() + " prüft nicht mit instanceof auf " + simpleName + ".");
        assertCastsOrBindsTo(method, checkedType);
    }

    /**
     * Asserts that the given method casts to the given type or binds it in an instanceof pattern.
     *
     * <p>Unlike {@link #assertHasInstanceOfWithCastOrPattern} this does not require the type check
     * itself, for methods whose task description lets students assume the type.</p>
     */
    public static void assertCastsOrBindsTo(CtMethod<?> method, Class<?> checkedType) {
        String source = normalized(method);
        String simpleName = checkedType.getSimpleName();
        assertTrue(
            source.contains("(" + simpleName + ")")
                || Pattern.compile("instanceof\\s+" + Pattern.quote(simpleName) + "\\s+[A-Za-z_$][A-Za-z0-9_$]*")
                .matcher(source)
                .find(),
            () -> method.getSimpleName() + " castet/bindet nicht auf " + simpleName + "."
        );
    }

    public static void assertInvokes(CtMethod<?> method, String invokedMethodName) {
        boolean found = method.getElements(new TypeFilter<>(CtInvocation.class))
            .stream()
            .anyMatch(invocation -> invokedMethodName.equals(invocation.getExecutable().getSimpleName()));
        assertTrue(found, () -> method.getSimpleName() + " ruft " + invokedMethodName + " nicht auf.");
    }

    public static void assertCreatesAtLeast(CtMethod<?> method, Class<?> createdType, int count) {
        long actual = method.getElements(new TypeFilter<>(CtConstructorCall.class))
            .stream()
            .filter(call -> typeMatches(call.getType(), createdType))
            .count();
        assertTrue(actual >= count, () -> method.getSimpleName() + " erzeugt nicht mindestens " + count
            + " Objekte vom Typ " + createdType.getSimpleName() + ".");
    }

    public static boolean hasConstructorCallWithArgumentCount(CtMethod<?> method, Class<?> createdType, int argumentCount) {
        return method.getElements(new TypeFilter<>(CtConstructorCall.class))
            .stream()
            .filter(call -> typeMatches(call.getType(), createdType))
            .anyMatch(call -> call.getArguments().size() == argumentCount);
    }

    public static int countConstructorCalls(Class<?> inspectedClass, String inspectedMethodName, Class<?> constructedClass,
                                           String constructorDescriptor) {
        String owner = org.objectweb.asm.Type.getInternalName(constructedClass);
        return countMethodInvocations(inspectedClass, inspectedMethodName, owner, "<init>", constructorDescriptor);
    }

    public static int countMethodInvocations(Class<?> inspectedClass, String inspectedMethodName, Class<?> ownerClass,
                                             String invokedMethodName, String methodDescriptor) {
        return countMethodInvocations(
            inspectedClass,
            inspectedMethodName,
            org.objectweb.asm.Type.getInternalName(ownerClass),
            invokedMethodName,
            methodDescriptor
        );
    }

    public static int countMethodInvocations(Class<?> inspectedClass, String inspectedMethodName, String ownerInternalName,
                                             String invokedMethodName, String methodDescriptor) {
        int[] count = {0};
        try {
            String classResource = "/" + org.objectweb.asm.Type.getInternalName(inspectedClass) + ".class";
            var inputStream = inspectedClass.getResourceAsStream(classResource);
            assertNotNull(inputStream, () -> "Die Klassendatei " + classResource + " wurde nicht gefunden.");
            ClassReader reader = new ClassReader(inputStream);
            reader.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override
                public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    MethodVisitor visitor = super.visitMethod(access, name, descriptor, signature, exceptions);
                    if (!inspectedMethodName.equals(name)) {
                        return visitor;
                    }
                    return new MethodVisitor(Opcodes.ASM9, visitor) {
                        @Override
                        public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface) {
                            if (ownerInternalName.equals(owner)
                                && invokedMethodName.equals(name)
                                && methodDescriptor.equals(descriptor)) {
                                count[0]++;
                            }
                            super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
                        }
                    };
                }
            }, 0);
        } catch (Exception exception) {
            fail("Bytecode von " + inspectedClass.getSimpleName() + " konnte nicht analysiert werden: " + exception.getMessage());
        }
        return count[0];
    }

    public static void assertImplementsInterface(Class<?> clazz, Class<?> interfaceClass) {
        assertTrue(interfaceClass.isAssignableFrom(clazz),
            () -> clazz.getSimpleName() + " implementiert " + interfaceClass.getSimpleName() + " nicht.");
    }

    public static void assertExtendsClass(Class<?> clazz, Class<?> superClass) {
        assertTrue(superClass.isAssignableFrom(clazz),
            () -> clazz.getSimpleName() + " erbt nicht von " + superClass.getSimpleName() + ".");
    }

    public static Field assertField(Class<?> clazz, String name, Class<?> type, int requiredModifiers) {
        var field = getDeclaredField(clazz, name);
        assertEquals(type, field.getType(), () -> "Das Attribut " + name + " hat den falschen Typ.");
        assertEquals(field.getModifiers() & requiredModifiers, requiredModifiers, () ->
            "Das Attribut " + name + " hat nicht die erwarteten Modifier.");
        return field;
    }

    public static void assertNotStatic(Field field) {
        assertFalse(Modifier.isStatic(field.getModifiers()),
            () -> "Das Attribut " + field.getName() + " muss ein Objektattribut sein und darf nicht static sein.");
    }

    public static Field getUniqueDeclaredFieldOfType(Class<?> clazz, Class<?> fieldType) {
        List<Field> fields = Arrays.stream(clazz.getDeclaredFields())
            .filter(field -> !field.isSynthetic())
            .filter(field -> field.getType() == fieldType)
            .toList();
        assertEquals(1, fields.size(), () -> clazz.getSimpleName() + " muss genau ein Attribut vom Typ "
            + fieldType.getSimpleName() + " besitzen.");
        return fields.getFirst();
    }

    public static String normalized(CtMethod<?> method) {
        return method.toString().replaceAll("\\s+", " ");
    }

    private static TypeLink getTypeLink(String typeName) {
        Collection<? extends TypeLink> types = H05_PACKAGE_LINK.getTypes();
        for (TypeLink typeLink : types) {
            if (typeLink.reflection().getName().equals(typeName)) {
                return typeLink;
            }
        }
        String simpleName = typeName.substring(typeName.lastIndexOf('.') + 1);
        return resolveByName(types, typeLink -> typeLink.reflection().getSimpleName(), simpleName);
    }

    private static boolean typeMatches(CtTypeReference<?> actual, Class<?> expected) {
        return actual != null && expected.getName().equals(actual.getQualifiedName());
    }

    private static CtTypeReference<?> getSpoonTypeRef(Class<?> clazz) {
        return SPOON_TYPE_CACHE.computeIfAbsent(clazz, cls -> {
            if (cls.getName().startsWith("h05.")) {
                CtType<?> ctType = SpoonUtils.getType(cls.getName());
                if (SPOON_FACTORY == null) {
                    SPOON_FACTORY = ctType.getFactory();
                }
                return ctType.getReference();
            }
            if (SPOON_FACTORY == null) {
                CtType<?> ctType = SpoonUtils.getType("h05.core.Item");
                SPOON_FACTORY = ctType.getFactory();
            }
            return SPOON_FACTORY.createCtTypeReference(clazz);
        });
    }
}
