package basics.worlds.racing;

import basics.core.BaseRobot;
import basics.core.GrippingArm;
import fopbot.Direction;
import fopbot.FieldEntity;
import fopbot.RobotFamily;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

import java.awt.*;

@StudentCreationRequired
public class RacingRobot extends BaseRobot implements GrippingArm {

    private int frozenTurns = 0;

    public RacingRobot(int x, int y, Direction direction, RobotFamily color) {
        super(x, y, direction,  color);
    }

    public boolean isFrozen()      { return frozenTurns > 0; }
    public void freeze(int turns)  { this.frozenTurns = turns; }

    public void tickStatus() {
        if (frozenTurns > 0) frozenTurns--;
    }

    @Override
    public void collect() {

    }
}
