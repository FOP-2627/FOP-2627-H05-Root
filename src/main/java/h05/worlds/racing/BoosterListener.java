package h05.worlds.racing;

import h05.worlds.racing.booster.Booster;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public interface BoosterListener {
    void boosterCollected(RacingRobot robot, Booster booster);
}
