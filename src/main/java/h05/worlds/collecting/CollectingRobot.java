package h05.worlds.collecting;

import h05.core.GrippingArm;
import h05.core.Item;
import h05.core.BaseRobot;
import h05.core.Backpack;
import h05.worlds.collecting.items.trash.Trash;
import h05.worlds.collecting.items.trash.types.Dangerous;
import fopbot.Direction;
import fopbot.FieldEntity;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class CollectingRobot extends BaseRobot implements Backpack, GrippingArm {

    private Item[] backpack;

    /**
     * Constructs a new RobotCollector at the specified position facing the given direction.
     *
     * @param x the initial x-coordinate of the robot
     * @param y the initial y-coordinate of the robot
     * @param direction the initial direction the robot is facing
     */
    @DoNotTouch
    public CollectingRobot(int x, int y, Direction direction) {
        super(x, y, direction);

        backpack = new Item[0];
    }

    /**
     * Scans all entities on the robot's current field and collects those that pass the safety check defined in isThatSave(FieldEntity).
     * Unsafe or non-collectible entities are silently skipped. Removes the item from the world.
     */
    @Override
    @DoNotTouch
    public void collect() {
        Item item = scanItemOnCurrentField();

        if (isItemSafeToPick(item)) {
            if(addItems(item))
                World.getGlobalWorld().removeFieldEntity(item);
        }

    }

    @StudentImplementationRequired
    public boolean addItems(Item... items){
        int length = backpack.length;

        if(hasWeightCapacityFor(items))
            extendBackpack(items);
        else return false;

        for (int i = 0; i < items.length; i++) {
            backpack[length + i] = items[i];
        }

        return true;
    }

    /**
     * Extends the backpack array by the exact number of provided items.
     *
     * @return a new extended backpack array containing the old items.
     */
    @DoNotTouch
    private void extendBackpack(Item... items){
        Item[] tmp = new Item[backpack.length + items.length];

        for(int i = 0; i < backpack.length; i++){
            tmp[i] = backpack[i];
        }

        backpack = tmp;
    }

    /**
     * Removes the first occurrence of the given item from the backpack and closes the resulting gap by shifting subsequent elements left.
     *
     * @return true if the item was found and removed; false otherwise
     */
    @StudentImplementationRequired
    @Override
    public boolean remove(Item item) {
        return false;
    }

    @StudentImplementationRequired
    @Override
    public Item[] getItems() {
        return backpack;
    }

    /**
     * Determines whether a given field entity is safe to pick up.
     *
     * <p>An entity is considered safe if all the following conditions hold:
     * <ul>
     *   <li>it does not implement {@link Dangerous}</li>
     *   <li>carrying it would not exceed the backpack's weight limit</li>
     * </ul>
     *
     * @param entity the field entity to evaluate
     * @return {@code true} if the entity can safely be added to the backpack;
     *         {@code false} otherwise
     */
    @StudentImplementationRequired
    private boolean isItemSafeToPick(FieldEntity entity) {
        if(!(entity instanceof Trash)){
            return false;
        }

        if (entity instanceof Dangerous item) {
            return item.getWarningLevel() <= 1;
        }

        return true;
    }
}
