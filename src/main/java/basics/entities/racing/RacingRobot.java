package basics.entities.racing;

import basics.entities.MyRobot;
import fopbot.Direction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public class RacingRobot extends MyRobot {

    private int frozenTurns = 0;

    public RacingRobot(int x, int y, Direction direction) {
        super(x, y, direction, 0);
    }

    public boolean isFrozen()      { return frozenTurns > 0; }
    public void freeze(int turns)  { this.frozenTurns = turns; }

    public void tickStatus() {
        if (frozenTurns > 0) frozenTurns--;
    }
}
