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
import h05.worlds.sorting.container.StorageFamily;
import h05.worlds.sorting.container.TrashStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import java.lang.reflect.InvocationTargetException;
import java.util.function.Predicate;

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
    public void testIsCorrectContainerInvokesAccepts() {
        TestUtils.assertInvokes(
            TestUtils.getSpoonMethod(SortingRobot.class, "isCorrectContainer", Item.class, TrashStorage.class),
            "accepts"
        );
    }

    @Test
    @Tag("H5.4.2")
    public void testIsCorrectContainerReturnsResultOfAccepts() throws Exception {
        SortingRobot robot = new SortingRobot(0, 0, Direction.RIGHT);
        Apple apple = new Apple(0, 0);
        Newspaper newspaper = new Newspaper(0, 0);

        assertTrue(isCorrectContainer(robot, apple, stubContainer(trash -> trash == apple)),
            "isCorrectContainer() muss true liefern, wenn der Container das übergebene Item akzeptiert.");
        assertFalse(isCorrectContainer(robot, newspaper, stubContainer(trash -> trash == apple)),
            "isCorrectContainer() muss false liefern, wenn der Container das übergebene Item nicht akzeptiert.");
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

    // Stub container, so that H5.4.2 is graded independently of the containers from H5.4.1.
    private static TrashStorage stubContainer(Predicate<Trash> accepts) {
        return new TrashStorage(0, 0) {
            @Override
            public boolean accepts(Trash trash) {
                return accepts.test(trash);
            }

            @Override
            public StorageFamily getFamily() {
                return StorageFamily.BROWN_TRASH_CONTAINER;
            }
        };
    }

    private static boolean isCorrectContainer(SortingRobot robot, Item item, TrashStorage container) throws Exception {
        var method = TestUtils.getDeclaredMethod(SortingRobot.class, "isCorrectContainer", Item.class, TrashStorage.class);
        method.setAccessible(true);
        try {
            return (boolean) method.invoke(robot, item, container);
        } catch (InvocationTargetException exception) {
            return fail("isCorrectContainer() hat für ein Item vom Typ " + item.getClass().getSimpleName()
                + " eine Exception geworfen: " + exception.getCause(), exception.getCause());
        }
    }

    private static boolean addItems(SortingRobot robot, Item... items) throws Exception {
        return (boolean) TestUtils.getMethod(SortingRobot.class, "addItems", Item[].class).invoke(robot, (Object) items);
    }
}
