package h05.worlds.racing;

import h05.core.BaseRobot;
import h05.core.Item;
import h05.worlds.racing.booster.Booster;
import fopbot.Direction;
import fopbot.RobotFamily;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

public class RacingRobot extends BaseRobot {

    private int frozenTurns = 0;

    public RacingRobot(int x, int y, Direction direction, RobotFamily color) {
        super(x, y, direction, color);
    }

    @StudentCreationRequired
    public void collect() {
    }

    @DoNotTouch
    public boolean isFrozen() {
        return frozenTurns > 0;
    }

    @DoNotTouch
    public void freeze(int turns) {
        this.frozenTurns = turns;
    }

    @DoNotTouch
    public void tickStatus() {
        if (frozenTurns > 0) frozenTurns--;
    }
}
