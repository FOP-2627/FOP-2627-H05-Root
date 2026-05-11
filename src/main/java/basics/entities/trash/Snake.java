package basics.entities.trash;

import basics.entities.Item;
import basics.entities.MyRobot;

import java.awt.*;

public class Snake extends Item implements Poisonous, Collectible {
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Snake(int x, int y) {
        super(x, y);
    }

    public void poison(){
        System.out.println("Oh, its getting dangerous here !");
    }

    public void poison(MyRobot robot) {
        robot.turnOff();
    }


    @Override
    public int getWeight() {
        return 10;
    }
}
