package basics.worlds.racing;

import basics.worlds.racing.booster.Booster;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public interface BoosterListener {
    void onBoosterCollected(RacingRobot robot, Booster booster);
}
