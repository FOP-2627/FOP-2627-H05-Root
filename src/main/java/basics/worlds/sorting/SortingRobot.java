package basics.worlds.sorting;

import basics.core.Item;
import basics.core.MyRobot;
import basics.entities.recycling.TrashStorage;
import basics.entities.trash.Trash;
import fopbot.Direction;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.Forbidden;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class SortingRobot extends MyRobot {

    private Item[] backpack;

    public SortingRobot(int x, int y, Direction direction) {
        super(x, y, direction);
        backpack = new Item[0];
    }

    public void loadBackpack(Item[] items){
        this.backpack = items;
    }

    public Item[] getBackpack(){
        return backpack;
    }

    public boolean isBackpackEmpty(){
        for(Item item : backpack){
            if(item != null){
                return false;
            }
        }
        return true;
    }

    @StudentImplementationRequired
    public void sortInto(){
        for(int i = 0; i < backpack.length; i++){
            if(backpack[i] == null){
                continue;
            }

            if(
                getY() < World.getHeight() - 1 &&
                    getItemOnField(getX(), getY() + 1) instanceof TrashStorage container &&
                    backpack[i] instanceof Trash trash &&
                    container.accepts(trash)

            ){
                container.add(backpack[i]);
                System.out.println("Put " + backpack[i].getClass().getSimpleName() + " into " + container.getClass().getSimpleName());
                backpack[i] = null;
            }
        }
    }

    @StudentImplementationRequired
    @Forbidden("setX() and setY()")
    public void goToContainer(TrashStorage storage){
        int targetX = storage.getX();
        int targetY = storage.getY() - 1;

        if(getX() < targetX){
            faceInGivenDirection(Direction.RIGHT);
        }
        else if(getX() > targetX){
            faceInGivenDirection(Direction.LEFT);
        }

        while(getX() != targetX){
            move();
        }

        if(getY() < targetY){
            faceInGivenDirection(Direction.UP);
        }
        else if(getY() > targetY){
            faceInGivenDirection(Direction.DOWN);
        }
        while(getY() != targetY){
            move();
        }

        faceInGivenDirection(Direction.UP);
    }


    // <editor-fold defaultstate="collapsed" desc="========== [ SYSTEM INTERNAL: DO NOT MODIFY BEYOND THIS POINT ] ==========">

    // ............................................................................
    // .                                                                          .
    // .    /\_/\  USER-LAND ENDS HERE                                            .
    // .   ( o.o ) Below lies the Abyss of Implementation Details.                .
    // .    > ^ <  No changes needed beyond this point.                           .
    // .                                                                          .
    // .                           ≽^•⩊•^≼                                        .
    // ............................................................................

    /**
     * Checks the given position and returns all items found on that field.
     *
     */
    @DoNotTouch
    private Item getItemOnField(int x, int y){
        return World.getGlobalWorld().getField(x, y)
            .getEntities()
            .stream()
            .filter(e -> e instanceof Item)
            .map(e -> (Item) e)
            .toList()
            .getFirst();
    }

    // </editor-fold>
}
