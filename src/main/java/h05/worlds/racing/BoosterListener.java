package h05.worlds.racing;

import h05.worlds.racing.booster.Booster;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public interface BoosterListener {
    void onBoosterCollected(RacingRobot robot, Booster booster);
}
