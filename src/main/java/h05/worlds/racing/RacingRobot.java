package h05.worlds.racing;

import h05.core.BaseRobot;
import h05.core.GrippingArm;
import h05.core.Item;
import h05.worlds.racing.booster.Booster;
import fopbot.Direction;
import fopbot.RobotFamily;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

public class RacingRobot extends BaseRobot implements GrippingArm {

    private int frozenTurns = 0;
    private final BoosterListener boosterListener;

    public RacingRobot(int x, int y, Direction direction, RobotFamily color, BoosterListener boosterListener) {
        super(x, y, direction, color);
        this.boosterListener = boosterListener;
    }

    @StudentCreationRequired
    @Override
    public void collect() {
        Item item = scanItemOnCurrentField();

        if (item instanceof Booster) {
            System.out.println("Booster found !");
            boosterListener.boosterCollected(this, (Booster) item);
        }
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
