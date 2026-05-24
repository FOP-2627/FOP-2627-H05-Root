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
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class CollectingRobot extends BaseRobot implements Backpack, GrippingArm {

    private Item[] backpack;

    /**
     * Constructs a new CollectingRobt at the specified position facing the given direction.
     * It has additional functionality: Collecting and storing.
     *
     * @param x the initial x-coordinate of the robot
     * @param y the initial y-coordinate of the robot
     * @param direction the initial direction the robot is facing
     */
    public CollectingRobot(int x, int y, Direction direction) {
        super(x, y, direction);

        backpack = new Item[0];
    }

    /**
     * Scans an entity on the robot's current field and collects it if it passes the safety check defined in isItemSafeToPick(FieldEntity).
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

    @StudentCreationRequired
    @Override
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
     * The additional slots are appended to the end of the array.
     *
     * @param items the items used to determine how many additional slots to add to the backpack
     *              (their values are not copied here)
     */
    @DoNotTouch
    private void extendBackpack(Item... items){
        Item[] tmp = new Item[backpack.length + items.length];

        for(int i = 0; i < backpack.length; i++){
            tmp[i] = backpack[i];
        }

        backpack = tmp;
    }

    @StudentCreationRequired
    @Override
    public boolean remove(Item item) {
        return false;
    }

    @StudentCreationRequired
    @Override
    public Item[] getItems() {
        return backpack;
    }

    /**
     * Determines whether a given field entity is safe to pick up.
     * An entity is considered safe if all the following conditions hold:
     *   - If it does implement {@link Dangerous}, warningLevel does not exceed 1.
     *   - It is of type {@link Trash}.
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
