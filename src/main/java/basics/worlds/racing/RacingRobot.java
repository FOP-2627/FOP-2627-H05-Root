package basics.worlds.racing;

import basics.core.BaseRobot;
import basics.core.BoosterListener;
import basics.core.GrippingArm;
import basics.core.Item;
import basics.worlds.racing.booster.Booster;
import fopbot.Direction;
import fopbot.RobotFamily;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public class RacingRobot extends BaseRobot implements GrippingArm {

    private int frozenTurns = 0;
    private BoosterListener boosterListener;

    public RacingRobot(int x, int y, Direction direction, RobotFamily color) {
        super(x, y, direction,  color);
    }

    public boolean isFrozen()      { return frozenTurns > 0; }
    public void freeze(int turns)  { this.frozenTurns = turns; }

    public void tickStatus() {
        if (frozenTurns > 0) frozenTurns--;
    }

    public void setBoosterListener(BoosterListener boosterListener){
        this.boosterListener = boosterListener;
    }

    /**
     * Detects items and decides whether a booster can be applied to the given robot.
     */
    @Override
    public void collect() {
        Item item = scanItemOnCurrentField();

        if(item instanceof Booster) {
            World.getGlobalWorld().removeFieldEntity(item);
            System.out.println("Booster found !");

            if(boosterListener != null){
                boosterListener.onBoosterCollected(this, (Booster) item);
            }
        }
    }
}
