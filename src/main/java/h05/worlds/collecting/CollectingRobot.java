package h05.worlds.collecting;

import fopbot.Direction;
import fopbot.World;
import h05.core.Backpack;
import h05.core.BaseRobot;
import h05.core.GrippingArm;
import h05.core.Item;
import h05.worlds.collecting.items.trash.Trash;
import h05.worlds.collecting.items.trash.types.Dangerous;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class CollectingRobot extends BaseRobot implements Backpack, GrippingArm {

    private Item[] backpack;

    /**
     * Constructs a new CollectingRobt at the specified position facing the given direction.
     * It has additional functionality: Collecting and storing.
     *
     * @param x         the initial x-coordinate of the robot
     * @param y         the initial y-coordinate of the robot
     * @param direction the initial direction the robot is facing
     */
    public CollectingRobot(int x, int y, Direction direction) {
        super(x, y, direction);

        backpack = new Item[0];
    }

    /**
     * Determines whether a given item is safe to pick up.
     * An item is considered safe if the following conditions hold:
     * - If it does implement {@link Dangerous}, warningLevel does not exceed 1.
     * - It is of type {@link Trash}.
     *
     * @param item the item to evaluate
     * @return {@code true} if the item can safely be added to the backpack;
     * {@code false} otherwise
     */
    @StudentImplementationRequired
    private boolean isItemSafeToPick(Item item) {
        if (!(item instanceof Trash)) {
            return false;
        }

        if (item instanceof Dangerous dangerousItem) {
            return dangerousItem.getWarningLevel() <= 1;
        }

        return true;
    }

    @Override
    @StudentImplementationRequired
    public void collect() {
        Item item = scanItemOnCurrentField();

        if (isItemSafeToPick(item)) {
            if (addItems(item))
                removeItemFromWorld(item);
        }
    }

    @StudentCreationRequired
    @Override
    public boolean addItems(Item... items) {
        int length = backpack.length;

        if (hasWeightCapacityFor(items))
            backpack = extendBackpack(backpack, items.length);
        else return false;

        for (int i = 0; i < items.length; i++) {
            backpack[length + i] = items[i];
        }

        return true;
    }

    @StudentCreationRequired
    @Override
    public boolean removeItem(Item item) {
        return false;
    }

    @StudentCreationRequired
    @Override
    public Item[] getItems() {
        return backpack;
    }

    /**
     * Extends the backpack array by the exact number of provided items.
     * The additional slots are appended to the end of the array.
     *
     * @param length used to determine how many additional slots to add to the backpack
     */
    @DoNotTouch
    private Item[] extendBackpack(Item[] backpack, int length) {
        Item[] tmp = new Item[backpack.length + length];

        //noinspection ManualArrayCopy we want to keep template code easy to understand for students
        for (int i = 0; i < backpack.length; i++) {
            tmp[i] = backpack[i];
        }

        return tmp;
    }

    /**
     * removes an item from the world
     *
     * @param item the item to remove
     */
    @DoNotTouch
    private void removeItemFromWorld(Item item) {
        World.getGlobalWorld().removeFieldEntity(item);
    }
}
