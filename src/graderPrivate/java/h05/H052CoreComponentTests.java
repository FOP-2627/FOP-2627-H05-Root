package h05;

import h05.core.Item;
import h05.worlds.collecting.items.trash.Apple;
import h05.worlds.collecting.items.trash.Newspaper;
import h05.worlds.collecting.items.trash.OldBattery;
import h05.worlds.collecting.items.trash.Petrol;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

@TestForSubmission
public class H052CoreComponentTests {

    @Test
    @Tag("H5.2.1")
    public void testGrippingArmInterface() {
        Class<?> grippingArm = grippingArmClass();
        assertTrue(grippingArm.isInterface(), "GrippingArm muss ein Interface sein.");
        TestUtils.assertDeclaresMethod(grippingArm, "collect", void.class);
    }

    @Test
    @Tag("H5.2.2")
    public void testBackpackInterfaceMethods() {
        Class<?> backpack = backpackClass();
        assertTrue(backpack.isInterface(), "Backpack muss ein Interface sein.");
        Method addItemsMethod = TestUtils.assertDeclaresMethod(backpack, "addItems", boolean.class, Item[].class);
        assertTrue(addItemsMethod.isVarArgs(),
            "addItems muss als Varargs-Methode deklariert sein.");
        TestUtils.assertDeclaresMethod(backpack, "removeItem", boolean.class, Item.class);
        TestUtils.assertDeclaresMethod(backpack, "getItems", Item[].class);
    }

    @Test
    @Tag("H5.2.3")
    public void testBackpackCapacityConstant() throws ReflectiveOperationException {
        var field = TestUtils.getDeclaredField(backpackClass(), "MAX_WEIGHT_CAPACITY");
        assertEquals(int.class, field.getType(), "MAX_WEIGHT_CAPACITY muss vom Typ int sein.");
        assertTrue(Modifier.isPublic(field.getModifiers()), "MAX_WEIGHT_CAPACITY muss public sein.");
        assertTrue(Modifier.isStatic(field.getModifiers()), "MAX_WEIGHT_CAPACITY muss static sein.");
        assertTrue(Modifier.isFinal(field.getModifiers()), "MAX_WEIGHT_CAPACITY muss final sein.");
        assertEquals(42, field.getInt(null), "MAX_WEIGHT_CAPACITY muss den Wert 42 haben.");
    }

    @Test
    @Tag("H5.2.3")
    public void testGetCurrentWeightCastsToCollectible() {
        TestUtils.assertCastsOrBindsTo(
            TestUtils.getSpoonMethod(backpackClass(), "getCurrentWeight"),
            collectibleClass()
        );
    }

    @Test
    @Tag("H5.2.3")
    public void testGetCurrentWeightReturnValue() throws ReflectiveOperationException {
        Random random = new Random(0xF052);
        var method = TestUtils.assertDeclaresMethod(backpackClass(), "getCurrentWeight", int.class);

        for (int i = 0; i < 5; i++) {
            WeightedItems weightedItems = randomWeightedItems(random, 4 + i);
            Object backpack = fakeBackpack(weightedItems.items());

            assertEquals(weightedItems.expectedWeight(), method.invoke(backpack),
                "getCurrentWeight() muss die Gewichte aller Gegenstände im Rucksack aufsummieren. Rucksackinhalt: "
                    + describe(weightedItems.items()));
        }
    }

    @Test
    @Tag("H5.2.3")
    public void testHasWeightCapacityForUsesTypeCheckAndCast() {
        TestUtils.assertHasInstanceOfWithCastOrPattern(
            TestUtils.getSpoonMethod(backpackClass(), "hasWeightCapacityFor", Item[].class),
            collectibleClass()
        );
    }

    @Test
    @Tag("H5.2.3")
    public void testHasWeightCapacityForReturnValue() throws ReflectiveOperationException {
        Object backpack = fakeBackpack(
            new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0),
            new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0)
        );

        var method = TestUtils.assertDeclaresMethod(backpackClass(), "hasWeightCapacityFor", boolean.class, Item[].class);
        assertEquals(true, method.invoke(backpack, (Object) new Item[]{new Newspaper(0, 0), new Item(0, 0)}),
            "hasWeightCapacityFor() muss bei Gewicht genau/unter Kapazität true liefern.");
        assertEquals(false, method.invoke(backpack, (Object) new Item[]{new Petrol(0, 0)}),
            "hasWeightCapacityFor() muss bei Überschreiten der Kapazität false liefern.");
    }

    private static Object fakeBackpack(Item... initialItems) {
        Class<?> backpack = backpackClass();
        Item[][] items = {initialItems};
        return Proxy.newProxyInstance(
            backpack.getClassLoader(),
            new Class<?>[]{backpack},
            (proxy, method, args) -> {
                if (method.isDefault()) {
                    return InvocationHandler.invokeDefault(proxy, method, args);
                }
                switch (method.getName()) {
                    case "addItems" -> {
                        items[0] = (Item[]) args[0];
                        return true;
                    }
                    case "removeItem" -> {
                        return false;
                    }
                    case "getItems" -> {
                        return items[0];
                    }
                }
                throw new UnsupportedOperationException(method.getName());
            }
        );
    }

    private static String describe(Item[] items) {
        return Arrays.stream(items)
            .map(item -> item.getClass().getSimpleName())
            .toList()
            .toString();
    }

    private static WeightedItems randomWeightedItems(Random random, int length) {
        Item[] items = new Item[length];
        int expectedWeight = 0;

        for (int i = 0; i < length; i++) {
            switch (random.nextInt(4)) {
                case 0 -> {
                    items[i] = new Apple(0, 0);
                    expectedWeight += 3;
                }
                case 1 -> {
                    items[i] = new Newspaper(0, 0);
                    expectedWeight += 1;
                }
                case 2 -> {
                    items[i] = new Petrol(0, 0);
                    expectedWeight += 5;
                }
                default -> {
                    items[i] = new OldBattery(0, 0);
                    expectedWeight += 2;
                }
            }
        }

        return new WeightedItems(items, expectedWeight);
    }

    private record WeightedItems(Item[] items, int expectedWeight) {}

    private static Class<?> grippingArmClass() {
        return TestUtils.typeLookup("h05.core.GrippingArm").reflection();
    }

    private static Class<?> backpackClass() {
        return TestUtils.typeLookup("h05.core.Backpack").reflection();
    }

    private static Class<?> collectibleClass() {
        return TestUtils.typeLookup("h05.worlds.collecting.items.trash.Collectible").reflection();
    }
}
