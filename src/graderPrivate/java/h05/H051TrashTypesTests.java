package h05;

import h05.worlds.collecting.items.trash.*;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Assertions2;
import org.tudalgo.algoutils.tutor.general.assertions.actual.Actual;
import org.tudalgo.algoutils.tutor.general.assertions.expected.Expected;
import org.tudalgo.algoutils.tutor.general.match.MatchingUtils;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;

@TestForSubmission
public class H051TrashTypesTests {

    @Test
    @Tag("H5.1.1")
    public void testRecyclingTypeEnum() {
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
    public void testTrashPropertyInterfacesExistAndInheritCorrectly() {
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
    public void testTrashPropertyInterfaceMethods() {
        TestUtils.assertDeclaresMethod(dangerousClass(), "getWarningLevel", int.class);
        TestUtils.assertDeclaresMethod(dangerousClass(), "warning", String.class);
        TestUtils.assertDeclaresMethod(recyclableClass(), "getRecyclingType", recyclingTypeClass());

        assertEquals(0, toxicClass().getDeclaredMethods().length, "Toxic darf keine eigenen Methoden deklarieren.");
    }

    @Test
    @Tag("H5.1.2")
    public void testFlammableDefaultWarning() throws ReflectiveOperationException {
        Class<?> flammableInterface = flammableClass();
        var warning = TestUtils.getDeclaredMethod(flammableInterface, "warning");
        assertTrue(warning.isDefault(), "Flammable.warning() muss eine Default-Methode sein.");
        Object flammable = Proxy.newProxyInstance(
            flammableInterface.getClassLoader(),
            new Class<?>[]{flammableInterface},
            InvocationHandler::invokeDefault
        );
        String expected = "This can burst into flames easily!";
        String actual = (String) warning.invoke(flammable);

        if (MatchingUtils.similarity(expected, actual) < TestUtils.MIN_SIMILARITY) {
            Assertions2.fail(Expected.of(expected), Actual.of(actual, false), emptyContext(),
                r -> "Flammable.warning() gibt nicht den geforderten String zurück.");
        }
    }

    @Test
    @Tag("H5.1.3")
    public void testTrashIsCollectibleAndAbstract() {
        TestUtils.getDeclaredMethod(collectibleClass(), "getWeight");
        TestUtils.assertImplementsInterface(Trash.class, collectibleClass());
        assertTrue(Modifier.isAbstract(Trash.class.getModifiers()), "Trash muss abstrakt sein.");
        assertThrows(NoSuchMethodException.class, () -> Trash.class.getDeclaredMethod("getWeight"),
            "Trash darf getWeight() nicht selbst implementieren.");
    }

    @Test
    @Tag("H5.1.4")
    public void testConcreteTrashClassHierarchyAndInterfaces() {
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
        assertEquals(1, TestUtils.getDeclaredMethod(oldBattery.getClass(), "getWarningLevel").invoke(oldBattery),
            "OldBattery hat das falsche WarningLevel.");
        String oldBatteryExpected = "Could leak acid!";
        String oldBatteryActual = (String) TestUtils.getDeclaredMethod(oldBattery.getClass(), "warning").invoke(oldBattery);
        if (MatchingUtils.similarity(oldBatteryExpected, oldBatteryActual) < TestUtils.MIN_SIMILARITY) {
            Assertions2.fail(Expected.of(oldBatteryExpected), Actual.of(oldBatteryActual, false), emptyContext(),
                r -> "OldBattery.warning() gibt den falschen String zurück.");
        }

        Petrol petrol = new Petrol(0, 0);
        assertEquals(5, TestUtils.getDeclaredMethod(petrol.getClass(), "getWeight").invoke(petrol),
            "Petrol hat das falsche Gewicht.");
        assertEquals(2, TestUtils.getDeclaredMethod(petrol.getClass(), "getWarningLevel").invoke(petrol),
            "Petrol hat das falsche WarningLevel.");
        assertTrue(flammableClass().isInstance(petrol), "Petrol muss Flammable implementieren.");
        String petrolExpected = "This can burst into flames easily!";
        String petrolActual = (String) TestUtils.getDeclaredMethod(flammableClass(), "warning").invoke(petrol);
        if (MatchingUtils.similarity(petrolExpected, petrolActual) < TestUtils.MIN_SIMILARITY) {
            Assertions2.fail(Expected.of(petrolExpected), Actual.of(petrolActual, false), emptyContext(),
                r -> "Petrol muss die Default-Warnung verwenden.");
        }
    }

    private static void assertTrashClass(Class<? extends Trash> clazz, Class<?>... interfaces) {
        TestUtils.assertClassIsConcrete(clazz);
        TestUtils.assertExtendsClass(clazz, Trash.class);
        for (Class<?> interfaceClass : interfaces) {
            TestUtils.assertImplementsInterface(clazz, interfaceClass);
        }
    }

    private static void assertTrashValues(Trash trash, int weight, String recyclingTypeName) throws Exception {
        assertEquals(weight, TestUtils.getDeclaredMethod(trash.getClass(), "getWeight").invoke(trash),
            trash.getClass().getSimpleName() + " hat das falsche Gewicht.");
        Class<?> recyclable = recyclableClass();
        assertTrue(recyclable.isInstance(trash), trash.getClass().getSimpleName() + " muss Recyclable implementieren.");
        Object recyclingType = TestUtils.getDeclaredMethod(recyclable, "getRecyclingType").invoke(trash);
        assertInstanceOf(Enum.class, recyclingType, "getRecyclingType() muss einen RecyclingType zurückgeben.");
        assertEquals(recyclingTypeName, ((Enum<?>) recyclingType).name(),
            trash.getClass().getSimpleName() + " hat den falschen RecyclingType.");
    }

    private static Class<?> recyclingTypeClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.types.RecyclingType").reflection();
    }

    private static Class<?> dangerousClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.types.Dangerous").reflection();
    }

    private static Class<?> toxicClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.types.Toxic").reflection();
    }

    private static Class<?> flammableClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.types.Flammable").reflection();
    }

    private static Class<?> recyclableClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.types.Recyclable").reflection();
    }

    private static Class<?> collectibleClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.Collectible").reflection();
    }
}
