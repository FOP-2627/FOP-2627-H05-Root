package h05;

import fopbot.Direction;
import fopbot.World;
import h05.core.Item;
import h05.worlds.collecting.CollectingRobot;
import h05.worlds.collecting.items.nonTrash.Snake;
import h05.worlds.collecting.items.trash.Apple;
import h05.worlds.collecting.items.trash.Newspaper;
import h05.worlds.collecting.items.trash.OldBattery;
import h05.worlds.collecting.items.trash.Petrol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import java.lang.reflect.Modifier;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@TestForSubmission
public class H053CollectingRobotTests {

    @BeforeEach
    public void resetWorld() {
        World.reset();
        World.setSize(10, 10);
        World.setVisible(false);
        World.setDelay(0);
    }

    @Test
    @Tag("H5.3.1")
    public void testBackpackAttributeAndInterfaceImplementation() throws NoSuchFieldException {
        var field = TestUtils.assertField(CollectingRobot.class, "backpack", Item[].class, Modifier.PRIVATE);
        TestUtils.assertNotStatic(field);
        TestUtils.assertImplementsInterface(CollectingRobot.class, backpackClass());
    }

    @Test
    @Tag("H5.3.1")
    public void testBackpackInitializationGetItemsAndRemoveItem() throws Exception {
        CollectingRobot robot = new CollectingRobot(0, 0, Direction.RIGHT);
        assertArrayEquals(new Item[0], getItems(robot), "Der Rucksack muss initial leer sein.");

        // Set the attribute directly so that this check does not depend on addItems() (H5.3.2).
        var field = TestUtils.getDeclaredField(CollectingRobot.class, "backpack");
        field.setAccessible(true);
        Item[] backpack = {new Apple(0, 0)};
        field.set(robot, backpack);
        assertSame(backpack, getItems(robot), "getItems() soll das backpack-Attribut zurückgeben.");

        TestUtils.assertDeclaresMethod(CollectingRobot.class, "removeItem", boolean.class, Item.class);
    }

    @Test
    @Tag("H5.3.2")
    public void testAddItemsExtendsArrayByCorrectAmount() throws Exception {
        CollectingRobot robot = new CollectingRobot(0, 0, Direction.RIGHT);
        Apple apple = new Apple(0, 0);
        Newspaper newspaper = new Newspaper(0, 0);
        OldBattery oldBattery = new OldBattery(0, 0);

        assertTrue(addItems(robot, apple, newspaper), "addItems() muss bei ausreichender Kapazität true zurückgeben.");
        assertEquals(2, getItems(robot).length, "Der Rucksack muss um die Anzahl der übergebenen Items erweitert werden.");

        assertTrue(addItems(robot, oldBattery), "Ein weiterer Gegenstand muss hinzugefügt werden können.");
        assertEquals(3, getItems(robot).length, "Der Rucksack muss bei erneutem addItems() weiter wachsen.");
    }

    @Test
    @Tag("H5.3.2")
    public void testAddItemsAssignsCorrectValuesAndRejectsTooHeavyItems() throws Exception {
        CollectingRobot robot = new CollectingRobot(0, 0, Direction.RIGHT);
        Apple apple = new Apple(0, 0);
        Newspaper newspaper = new Newspaper(0, 0);
        OldBattery oldBattery = new OldBattery(0, 0);

        addItems(robot, apple);
        addItems(robot, newspaper, oldBattery);

        assertEquals(Set.of(apple, newspaper, oldBattery), Set.of(getItems(robot)),
            "addItems() muss alle übergebenen Gegenstände ins Array schreiben.");

        Petrol[] tooHeavy = new Petrol[]{
            new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0),
            new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0)
        };

        assertFalse(addItems(robot, tooHeavy),
            "addItems() muss false zurückgeben, wenn die Kapazität überschritten wird.");
        assertEquals(Set.of(apple, newspaper, oldBattery), Set.of(getItems(robot)),
            "addItems() darf bei überschrittener Kapazität keinen Gegenstand hinzufügen.");
    }

    @Test
    @Tag("H5.3.3")
    public void testCollectFiltersNonTrashItems() throws Exception {
        CollectingRobot robot = new CollectingRobot(0, 0, Direction.RIGHT);
        Snake snake = new Snake(0, 0);
        Apple apple = new Apple(0, 0);

        assertFalse(isItemSafeToPick(robot, snake), "Nicht-Trash darf nicht als sicher zum Aufheben gelten.");
        assertTrue(isItemSafeToPick(robot, apple),
            "Trash muss weiterhin als sicher gelten, damit Nicht-Trash gezielt gefiltert wird.");
    }

    @Test
    @Tag("H5.3.3")
    public void testCollectFiltersOnlyDangerousItemsWithWarningLevelGreaterThanOne() throws Exception {
        CollectingRobot robot = new CollectingRobot(0, 0, Direction.RIGHT);
        OldBattery oldBattery = new OldBattery(0, 0);
        Petrol petrol = new Petrol(0, 0);

        assertTrue(isItemSafeToPick(robot, oldBattery),
            "Gefährlicher Müll mit WarningLevel 1 muss als sicher zum Aufheben gelten.");
        assertFalse(isItemSafeToPick(robot, petrol),
            "Gefährlicher Müll mit WarningLevel größer als 1 darf nicht als sicher zum Aufheben gelten.");
    }

    @Test
    @Tag("H5.3.4")
    public void testCollectMethodImplementation() throws Exception {
        TestUtils.assertImplementsInterface(CollectingRobot.class, grippingArmClass());

        CollectingRobot robot = new CollectingRobot(0, 0, Direction.RIGHT);
        Apple apple = new Apple(0, 0);
        World.getGlobalWorld().placeFieldEntity(apple);

        robot.collect();

        assertArrayEquals(new Item[]{apple}, getItems(robot), "collect() muss sichere Items in den Rucksack legen.");
        assertFalse(World.getGlobalWorld().getAllFieldEntities().contains(apple),
            "collect() muss eingesammelte Items aus der Welt entfernen.");

        resetWorld();
        CollectingRobot unsafeRobot = new CollectingRobot(0, 0, Direction.RIGHT);
        Petrol petrol = new Petrol(0, 0);
        World.getGlobalWorld().placeFieldEntity(petrol);

        unsafeRobot.collect();

        assertArrayEquals(new Item[0], getItems(unsafeRobot),
            "collect() darf unsichere Items nicht in den Rucksack legen.");
        assertTrue(World.getGlobalWorld().getAllFieldEntities().contains(petrol),
            "collect() darf unsichere Items nicht aus der Welt entfernen.");
    }

    private static boolean addItems(CollectingRobot robot, Item... items) throws Exception {
        return (boolean) TestUtils.getMethod(CollectingRobot.class, "addItems", Item[].class).invoke(robot, (Object) items);
    }

    private static Item[] getItems(CollectingRobot robot) throws Exception {
        return (Item[]) TestUtils.getMethod(CollectingRobot.class, "getItems").invoke(robot);
    }

    private static boolean isItemSafeToPick(CollectingRobot robot, Item item) throws Exception {
        var method = TestUtils.getDeclaredMethod(CollectingRobot.class, "isItemSafeToPick", Item.class);
        method.setAccessible(true);
        return (boolean) method.invoke(robot, item);
    }

    private static Class<?> backpackClass() {
        return TestUtils.typeLookup("h05.core.Backpack").reflection();
    }

    private static Class<?> grippingArmClass() {
        return TestUtils.typeLookup("h05.core.GrippingArm").reflection();
    }
}
