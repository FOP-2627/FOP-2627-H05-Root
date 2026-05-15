package basics.core;

import basics.worlds.racing.RacingRobot;
import basics.worlds.racing.booster.Booster;

public interface BoosterListener {
    void onBoosterCollected(RacingRobot robot, Booster booster);
}
