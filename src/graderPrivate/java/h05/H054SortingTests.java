package h05;

import fopbot.Direction;
import fopbot.World;
import h05.core.Item;
import h05.worlds.collecting.items.trash.*;
import h05.worlds.sorting.SortingRegisseur;
import h05.worlds.sorting.SortingRobot;
import h05.worlds.sorting.container.BrownContainer;
import h05.worlds.sorting.container.GreenContainer;
import h05.worlds.sorting.container.HazardContainer;
import h05.worlds.sorting.container.TrashStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import static org.junit.jupiter.api.Assertions.*;

@TestForSubmission
public class H054SortingTests {

    @BeforeEach
    public void resetWorld() {
        World.reset();
        World.setSize(10, 10);
        World.setVisible(false);
        World.setDelay(0);
    }

    @Test
    @Tag("H5.4.1")
    public void testBrownContainerAcceptsOnlyBioTrash() {
        BrownContainer container = new BrownContainer(0, 0);
        assertTrue(container.accepts(new Apple(0, 0)), "BrownContainer muss BIO-Müll akzeptieren.");
        assertTrue(container.accepts(new Banana(0, 0)), "BrownContainer muss BIO-Müll akzeptieren.");
        assertFalse(container.accepts(new Newspaper(0, 0)), "BrownContainer darf PAPER-Müll nicht akzeptieren.");
        assertFalse(container.accepts(new OldBattery(0, 0)), "BrownContainer darf BATTERY-Müll nicht akzeptieren.");
        assertFalse(container.accepts(new Petrol(0, 0)), "BrownContainer darf nicht-recyclebaren Müll nicht akzeptieren.");
    }

    @Test
    @Tag("H5.4.1")
    public void testGreenContainerAcceptsOnlyPaperTrash() {
        GreenContainer container = new GreenContainer(0, 0);
        assertTrue(container.accepts(new Newspaper(0, 0)), "GreenContainer muss PAPER-Müll akzeptieren.");
        assertFalse(container.accepts(new Apple(0, 0)), "GreenContainer darf BIO-Müll nicht akzeptieren.");
        assertFalse(container.accepts(new OldBattery(0, 0)), "GreenContainer darf BATTERY-Müll nicht akzeptieren.");
        assertFalse(container.accepts(new Petrol(0, 0)), "GreenContainer darf nicht-recyclebaren Müll nicht akzeptieren.");
    }

    @Test
    @Tag("H5.4.1")
    public void testHazardContainerAcceptsOnlyDangerousTrash() {
        HazardContainer container = new HazardContainer(0, 0);
        assertTrue(container.accepts(new OldBattery(0, 0)), "HazardContainer muss Toxic/Dangerous-Müll akzeptieren.");
        assertTrue(container.accepts(new Petrol(0, 0)), "HazardContainer muss Flammable/Dangerous-Müll akzeptieren.");
        assertFalse(container.accepts(new Apple(0, 0)), "HazardContainer darf ungefährlichen Müll nicht akzeptieren.");
        assertFalse(container.accepts(new Newspaper(0, 0)), "HazardContainer darf ungefährlichen Müll nicht akzeptieren.");
    }

    @Test
    @Tag("H5.4.2")
    public void testIsCorrectContainerChecksItemForTrashWithCast() {
        TestUtils.assertHasInstanceOfWithCastOrPattern(
            TestUtils.getSpoonMethod(SortingRobot.class, "isCorrectContainer", Item.class, TrashStorage.class),
            Trash.class
        );
    }

    @Test
    @Tag("H5.4.2")
    public void testIsCorrectContainerInvokesAccepts() {
        TestUtils.assertInvokes(
            TestUtils.getSpoonMethod(SortingRobot.class, "isCorrectContainer", Item.class, TrashStorage.class),
            "accepts"
        );
    }

    @Test
    @Tag("H5.4.3")
    public void testSortingRobotAddItemsOverwritesOnlyWithinCapacity() throws Exception {
        SortingRobot robot = new SortingRobot(0, 0, Direction.RIGHT);
        Apple apple = new Apple(0, 0);
        Newspaper newspaper = new Newspaper(0, 0);

        assertTrue(addItems(robot, apple, newspaper), "addItems() muss bei ausreichender Kapazität true zurückgeben.");
        assertArrayEquals(new Item[]{apple, newspaper}, robot.getItems(),
            "addItems() muss das backpack-Attribut mit dem aktuellen Parameter überschreiben.");

        Petrol[] tooHeavy = new Petrol[]{
            new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0),
            new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0), new Petrol(0, 0)
        };
        assertFalse(addItems(robot, tooHeavy), "addItems() muss false liefern, wenn das maximale Tragegewicht überschritten wird.");
        assertArrayEquals(new Item[]{apple, newspaper}, robot.getItems(),
            "addItems() darf das backpack-Attribut bei Überschreiten der Kapazität nicht überschreiben.");
    }

    @Test
    @Tag("H5.4.4")
    public void testSortingRegisseurPacksBackpackWithAtLeastTwoTrashObjects() {
        int addItemsCalls = TestUtils.countMethodInvocations(
            SortingRegisseur.class,
            "spawnRobots",
            SortingRobot.class,
            "addItems",
            "([Lh05/core/Item;)Z"
        );
        int trashConstructorCalls =
            TestUtils.countConstructorCalls(SortingRegisseur.class, "spawnRobots", Newspaper.class, "(II)V")
                + TestUtils.countConstructorCalls(SortingRegisseur.class, "spawnRobots", Apple.class, "(II)V")
                + TestUtils.countConstructorCalls(SortingRegisseur.class, "spawnRobots", Banana.class, "(II)V")
                + TestUtils.countConstructorCalls(SortingRegisseur.class, "spawnRobots", OldBattery.class, "(II)V")
                + TestUtils.countConstructorCalls(SortingRegisseur.class, "spawnRobots", Petrol.class, "(II)V");

        assertTrue(addItemsCalls >= 1, "spawnRobots() muss addItems(...) aufrufen.");
        assertTrue(trashConstructorCalls >= 2,
            "spawnRobots() muss addItems(...) mit mindestens zwei neu erzeugten Trash-Objekten vorbereiten.");
    }

    private static boolean addItems(SortingRobot robot, Item... items) throws Exception {
        return (boolean) SortingRobot.class.getMethod("addItems", Item[].class).invoke(robot, (Object) items);
    }
}
