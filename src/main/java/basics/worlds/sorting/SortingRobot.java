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

/**
 * A robot that carries a backpack of pre-collected trash items and sorts them
 * into the correct recycling containers placed in the world.
 */
public class SortingRobot extends MyRobot {

    private Item[] backpack;

    public SortingRobot(int x, int y, Direction direction) {
        super(x, y, direction);
        backpack = new Item[0];
    }

    /**
     * Pre-loads the robot's backpack with the given items.
     * This simulates the result of the collection phase from World 1.
     */
    @DoNotTouch
    public void loadBackpack(Item[] items){
        this.backpack = items;
    }

    /**
     * Returns the current contents of the backpack.
     * Slots that have been sorted out are null.
     *
     * @return the backpack array; never null
     */
    @DoNotTouch
    public Item[] getBackpack(){
        return backpack;
    }

    /**
     * Returns true if every slot in the backpack is null,
     * indicating that all items have been successfully sorted.
     *
     * @return true if no items remain in the backpack; false otherwise
     */
    @DoNotTouch
    public boolean isBackpackEmpty(){
        for(Item item : backpack){
            if(item != null){
                return false;
            }
        }
        return true;
    }

    /**
     * Attempts to deposit every item in the backpack into the container
     * located on the field directly in front of the robot (one step in the
     * direction the robot is currently facing).
     * Successfully deposited items are set to null in the backpack.
     */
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

    /**
     * Navigates the robot to the field directly in front of the given container, then turns to face it.
     *
     * @param storage the target container to navigate to
     */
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
     * Returns the first Item found on the specified field.
     *
     * @param x the x-coordinate of the field to inspect
     * @param y the y-coordinate of the field to inspect
     * @return the first Item present on that field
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
