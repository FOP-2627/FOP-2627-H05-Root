package basics.entities;

import fopbot.*;

public class MyRobot extends Robot {

    public MyRobot(int x, int y, Direction direction, int coins) {
        super(x, y, direction, coins);
    }

    public boolean isOnItem(){
        return World.getGlobalWorld().getField(this.getX(), this.getY()).getEntities().stream()
            .anyMatch(Item.class::isInstance);
    }

    public void faceInGivenDirection(Direction dir){
        while(!getDirection().equals(dir)){
            turnLeft();
        }
    }
}
