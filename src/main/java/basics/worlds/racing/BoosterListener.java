package basics.worlds.racing;

import basics.worlds.racing.booster.Booster;

public interface BoosterListener {
    void onBoosterCollected(RacingRobot robot, Booster booster);
}
