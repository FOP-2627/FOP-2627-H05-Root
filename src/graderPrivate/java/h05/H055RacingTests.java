package h05;

import fopbot.Direction;
import fopbot.RobotFamily;
import fopbot.World;
import h05.core.Item;
import h05.worlds.racing.RacingRegisseur;
import h05.worlds.racing.RacingRobot;
import h05.worlds.racing.booster.Booster;
import h05.worlds.racing.booster.BoosterFamily;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestForSubmission
public class H055RacingTests {

    @BeforeEach
    public void resetWorld() {
        World.reset();
        World.setSize(10, 10);
        World.setVisible(false);
        World.setDelay(0);
    }

    @Test
    @Tag("H5.5.1")
    public void testBoosterListenerInterfaceAndRegisseurImplementation() {
        Class<?> boosterListener = boosterListenerClass();
        assertTrue(boosterListener.isInterface(), "BoosterListener muss ein Interface sein.");
        TestUtils.assertDeclaresMethod(boosterListener, "boosterCollected", void.class, RacingRobot.class, Booster.class);
        TestUtils.assertImplementsInterface(RacingRegisseur.class, boosterListener);
        TestUtils.assertDeclaresMethod(RacingRegisseur.class, "boosterCollected", void.class, RacingRobot.class, Booster.class);
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotListenerAttributeAndConstructor() throws Exception {
        // The exercise sheet only prescribes type and visibility of the attribute, not its name.
        var field = TestUtils.getUniqueDeclaredFieldOfType(RacingRobot.class, boosterListenerClass());
        assertTrue(Modifier.isPrivate(field.getModifiers()), "Das Attribut vom Typ BoosterListener muss private sein.");
        TestUtils.assertNotStatic(field);

        Object listener = recordingListener(new ArrayList<>());
        RacingRobot robot = newRacingRobot(listener);

        field.setAccessible(true);
        assertSame(listener, field.get(robot),
            "Der Konstruktor muss das Objektattribut mit dem Konstruktorparameter initialisieren.");
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotCollectInvokesScanItemOnCurrentField() {
        TestUtils.assertInvokes(TestUtils.getSpoonMethod(RacingRobot.class, "collect"), "scanItemOnCurrentField");
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotCollectInvokesBoosterCollectedWithThisAndCast() throws Exception {
        List<Object[]> calls = new ArrayList<>();
        RacingRobot robot = newRacingRobot(recordingListener(calls));
        Booster booster = new Booster(0, 0, BoosterFamily.SPEED);
        World.getGlobalWorld().placeFieldEntity(booster);

        robot.collect();

        assertEquals(1, calls.size(),
            "collect() muss boosterCollected genau einmal aufrufen, wenn auf dem aktuellen Feld ein Booster liegt.");
        assertSame(robot, calls.getFirst()[0], "collect() muss boosterCollected mit this als erstem Argument aufrufen.");
        assertSame(booster, calls.getFirst()[1],
            "collect() muss boosterCollected mit dem gefundenen Booster als zweitem Argument aufrufen.");
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotCollectIgnoresNonBoosterItems() throws Exception {
        List<Object[]> calls = new ArrayList<>();
        RacingRobot robot = newRacingRobot(recordingListener(calls));
        World.getGlobalWorld().placeFieldEntity(new Item(0, 0));

        assertDoesNotThrow(robot::collect,
            "collect() darf keine Exception werfen, wenn das Item auf dem aktuellen Feld kein Booster ist.");
        assertEquals(0, calls.size(),
            "collect() darf boosterCollected nicht aufrufen, wenn das Item auf dem aktuellen Feld kein Booster ist.");
    }

    @Test
    @Tag("H5.5.3")
    public void testSpawnRobotsUsesAdjustedRacingRobotConstructor() {
        int constructorCalls = TestUtils.countConstructorCalls(
            RacingRegisseur.class,
            "spawnRobots",
            RacingRobot.class,
            "(IILfopbot/Direction;Lfopbot/RobotFamily;Lh05/worlds/racing/BoosterListener;)V"
        );
        assertEquals(3, constructorCalls,
            "spawnRobots() muss alle drei RacingRobots mit dem angepassten Konstruktor erzeugen.");
    }

    /**
     * Creates a BoosterListener that records the arguments of every boosterCollected call.
     */
    private static Object recordingListener(List<Object[]> calls) {
        Class<?> boosterListener = boosterListenerClass();
        return Proxy.newProxyInstance(
            boosterListener.getClassLoader(),
            new Class<?>[]{boosterListener},
            (proxy, method, args) -> {
                if ("boosterCollected".equals(method.getName())) {
                    calls.add(args);
                    return null;
                }
                // Object methods such as toString(), which JUnit uses for failure messages.
                return switch (method.getName()) {
                    case "equals" -> proxy == args[0];
                    case "hashCode" -> System.identityHashCode(proxy);
                    default -> "RecordingBoosterListener";
                };
            }
        );
    }

    private static RacingRobot newRacingRobot(Object listener) throws Exception {
        var constructor = RacingRobot.class.getDeclaredConstructor(
            int.class, int.class, Direction.class, RobotFamily.class, boosterListenerClass()
        );
        return constructor.newInstance(0, 0, Direction.UP, RobotFamily.SQUARE_ORANGE, listener);
    }

    private static Class<?> boosterListenerClass() {
        return TestUtils.typeLookup("h05.worlds.racing.BoosterListener").reflection();
    }
}
