package h05;

import h05.worlds.collecting.items.trash.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@TestForSubmission
public class H051TrashTypesTests {

    @Test
    @Tag("H5.1.1")
    public void testRecyclingTypeEnum() throws ClassNotFoundException {
        Class<?> recyclingTypeClass = recyclingTypeClass();
        assertTrue(recyclingTypeClass.isEnum(), "RecyclingType muss eine Enumeration sein.");
        assertEquals(
            Set.of("PAPER", "BATTERY", "BIO"),
            java.util.Arrays.stream(recyclingTypeClass.getEnumConstants())
                .map(constant -> ((Enum<?>) constant).name())
                .collect(Collectors.toSet()),
            "RecyclingType muss genau die Konstanten PAPER, BATTERY und BIO enthalten."
        );
    }

    @Test
    @Tag("H5.1.2")
    public void testTrashPropertyInterfacesExistAndInheritCorrectly() throws ClassNotFoundException {
        Class<?> dangerous = dangerousClass();
        Class<?> toxic = toxicClass();
        Class<?> flammable = flammableClass();
        Class<?> recyclable = recyclableClass();

        assertTrue(dangerous.isInterface(), "Dangerous muss ein Interface sein.");
        assertTrue(toxic.isInterface(), "Toxic muss ein Interface sein.");
        assertTrue(flammable.isInterface(), "Flammable muss ein Interface sein.");
        assertTrue(recyclable.isInterface(), "Recyclable muss ein Interface sein.");

        TestUtils.assertImplementsInterface(toxic, dangerous);
        TestUtils.assertImplementsInterface(flammable, dangerous);
    }

    @Test
    @Tag("H5.1.2")
    public void testTrashPropertyInterfaceMethods() throws NoSuchMethodException, ClassNotFoundException {
        TestUtils.assertDeclaresMethod(dangerousClass(), "getWarningLevel", int.class);
        TestUtils.assertDeclaresMethod(dangerousClass(), "warning", String.class);
        TestUtils.assertDeclaresMethod(recyclableClass(), "getRecyclingType", recyclingTypeClass());

        assertEquals(0, toxicClass().getDeclaredMethods().length, "Toxic darf keine eigenen Methoden deklarieren.");
    }

    @Test
    @Tag("H5.1.2")
    public void testFlammableDefaultWarning() throws ReflectiveOperationException {
        Class<?> flammableInterface = flammableClass();
        var warning = flammableInterface.getDeclaredMethod("warning");
        assertTrue(warning.isDefault(), "Flammable.warning() muss eine Default-Methode sein.");
        Object flammable = Proxy.newProxyInstance(
            flammableInterface.getClassLoader(),
            new Class<?>[]{flammableInterface},
            (proxy, method, args) -> InvocationHandler.invokeDefault(proxy, method, args)
        );
        assertEquals("This can burst into flames easily!", warning.invoke(flammable),
            "Flammable.warning() gibt nicht den geforderten String zurück.");
    }

    @Test
    @Tag("H5.1.3")
    public void testTrashIsCollectibleAndAbstract() throws NoSuchMethodException, ClassNotFoundException {
        TestUtils.assertImplementsInterface(Trash.class, collectibleClass());
        assertTrue(Modifier.isAbstract(Trash.class.getModifiers()), "Trash muss abstrakt sein.");
        assertThrows(NoSuchMethodException.class, () -> Trash.class.getDeclaredMethod("getWeight"),
            "Trash darf getWeight() nicht selbst implementieren.");
    }

    @Test
    @Tag("H5.1.4")
    public void testConcreteTrashClassHierarchyAndInterfaces() throws ClassNotFoundException {
        assertTrashClass(Apple.class, recyclableClass());
        assertTrashClass(Banana.class, recyclableClass());
        assertTrashClass(Newspaper.class, recyclableClass());
        assertTrashClass(OldBattery.class, toxicClass(), recyclableClass());
        assertTrashClass(Petrol.class, flammableClass());
    }

    @Test
    @Tag("H5.1.4")
    public void testConcreteTrashMethodResults() throws Exception {
        assertTrashValues(new Apple(0, 0), 3, "BIO");
        assertTrashValues(new Banana(0, 0), 3, "BIO");
        assertTrashValues(new Newspaper(0, 0), 1, "PAPER");
        assertTrashValues(new OldBattery(0, 0), 2, "BATTERY");

        OldBattery oldBattery = new OldBattery(0, 0);
        assertEquals(1, oldBattery.getClass().getDeclaredMethod("getWarningLevel").invoke(oldBattery),
            "OldBattery hat das falsche WarningLevel.");
        assertEquals("Could leak acid!", oldBattery.getClass().getDeclaredMethod("warning").invoke(oldBattery),
            "OldBattery.warning() gibt den falschen String zurück.");

        Petrol petrol = new Petrol(0, 0);
        assertEquals(5, petrol.getClass().getDeclaredMethod("getWeight").invoke(petrol),
            "Petrol hat das falsche Gewicht.");
        assertEquals(2, petrol.getClass().getDeclaredMethod("getWarningLevel").invoke(petrol),
            "Petrol hat das falsche WarningLevel.");
        assertTrue(flammableClass().isInstance(petrol), "Petrol muss Flammable implementieren.");
        assertEquals("This can burst into flames easily!", flammableClass().getDeclaredMethod("warning").invoke(petrol),
            "Petrol muss die Default-Warnung verwenden.");
    }

    private static void assertTrashClass(Class<? extends Trash> clazz, Class<?>... interfaces) {
        TestUtils.assertClassIsConcrete(clazz);
        TestUtils.assertExtendsClass(clazz, Trash.class);
        for (Class<?> interfaceClass : interfaces) {
            TestUtils.assertImplementsInterface(clazz, interfaceClass);
        }
    }

    private static void assertTrashValues(Trash trash, int weight, String recyclingTypeName) throws Exception {
        assertEquals(weight, trash.getClass().getDeclaredMethod("getWeight").invoke(trash),
            trash.getClass().getSimpleName() + " hat das falsche Gewicht.");
        Class<?> recyclable = recyclableClass();
        assertTrue(recyclable.isInstance(trash), trash.getClass().getSimpleName() + " muss Recyclable implementieren.");
        Object recyclingType = recyclable.getDeclaredMethod("getRecyclingType").invoke(trash);
        assertInstanceOf(Enum.class, recyclingType, "getRecyclingType() muss einen RecyclingType zurückgeben.");
        assertEquals(recyclingTypeName, ((Enum<?>) recyclingType).name(),
            trash.getClass().getSimpleName() + " hat den falschen RecyclingType.");
    }

    private static Class<?> recyclingTypeClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.collecting.items.trash.types.RecyclingType");
    }

    private static Class<?> dangerousClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.collecting.items.trash.types.Dangerous");
    }

    private static Class<?> toxicClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.collecting.items.trash.types.Toxic");
    }

    private static Class<?> flammableClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.collecting.items.trash.types.Flammable");
    }

    private static Class<?> recyclableClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.collecting.items.trash.types.Recyclable");
    }

    private static Class<?> collectibleClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.collecting.items.trash.Collectible");
    }
}
