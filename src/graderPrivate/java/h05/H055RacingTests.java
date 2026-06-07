package h05;

import fopbot.Direction;
import fopbot.RobotFamily;
import fopbot.World;
import h05.worlds.racing.RacingRegisseur;
import h05.worlds.racing.RacingRobot;
import h05.worlds.racing.booster.Booster;
import h05.worlds.racing.booster.BoosterFamily;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;

import java.lang.reflect.Proxy;
import java.lang.reflect.Modifier;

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
    public void testBoosterListenerInterfaceAndRegisseurImplementation() throws NoSuchMethodException, ClassNotFoundException {
        Class<?> boosterListener = boosterListenerClass();
        assertTrue(boosterListener.isInterface(), "BoosterListener muss ein Interface sein.");
        TestUtils.assertDeclaresMethod(boosterListener, "boosterCollected", void.class, RacingRobot.class, Booster.class);
        TestUtils.assertImplementsInterface(RacingRegisseur.class, boosterListener);
        TestUtils.assertDeclaresMethod(RacingRegisseur.class, "boosterCollected", void.class, RacingRobot.class, Booster.class);
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotListenerAttributeAndConstructor() throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException {
        Class<?> boosterListener = boosterListenerClass();
        var field = RacingRobot.class.getDeclaredField("boosterListener");
        assertEquals(boosterListener, field.getType(), "boosterListener muss vom Typ BoosterListener sein.");
        assertTrue(Modifier.isPrivate(field.getModifiers()), "boosterListener muss private sein.");

        var constructor = RacingRobot.class.getDeclaredConstructor(
            int.class, int.class, Direction.class, RobotFamily.class, boosterListener
        );
        assertNotNull(constructor, "RacingRobot muss den BoosterListener im Konstruktor entgegennehmen.");

        var robotType = TestUtils.getSpoonType(RacingRobot.class);
        assertTrue(robotType.toString().contains("this.boosterListener = boosterListener"),
            "Der Konstruktor muss das Objektattribut mit dem Konstruktorparameter initialisieren.");
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotCollectInvokesScanItemOnCurrentField() {
        TestUtils.assertInvokes(TestUtils.getSpoonMethod(RacingRobot.class, "collect"), "scanItemOnCurrentField");
    }

    @Test
    @Tag("H5.5.2")
    public void testRacingRobotCollectInvokesBoosterCollectedWithThisAndCast() {
        var method = TestUtils.getSpoonMethod(RacingRobot.class, "collect");
        String source = TestUtils.normalized(method);

        TestUtils.assertInvokes(method, "boosterCollected");
        assertTrue(source.contains("boosterCollected(this,"),
            "collect() muss boosterCollected mit this als erstem Argument aufrufen.");
        assertTrue(source.contains("(Booster)"),
            "collect() muss das gefundene Item beim boosterCollected-Aufruf auf Booster casten.");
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

    private static Class<?> boosterListenerClass() throws ClassNotFoundException {
        return Class.forName("h05.worlds.racing.BoosterListener");
    }
}
