package basics.entities;

import fopbot.*;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public abstract class MyRobot extends Robot {

    /**
     * Represents the base robot class shared across all three worlds.
     * Provides the ability to turn towards a given direction and to detect whether an Item is present on the robot's current field.
     *
     * @param x the initial x-coordinate of the robot in the world
     * @param y the initial y-coordinate of the robot in the world
     * @param direction the direction the robot is facing at spawn
     */
    public MyRobot(int x, int y, Direction direction) {
        super(x, y, direction, 0);
    }

    /**
     * Checks whether at least one Item is present on the robot's current field.
     *
     * @return true if the robot shares its field with at least one Item; false otherwise
     */
    @DoNotTouch
    public boolean isOnItem(){
        return World.getGlobalWorld().getField(this.getX(), this.getY()).getEntities().stream()
            .anyMatch(Item.class::isInstance);
    }

    /**
     * Rotates the robot left until it faces the specified direction.
     *
     * @param dir the desired direction the robot should face after the call
     */
    @StudentImplementationRequired
    public void faceInGivenDirection(Direction dir){
        while(!getDirection().equals(dir)){
            turnLeft();
        }
    }
}
