package h05.worlds.collecting;

import fopbot.Direction;
import fopbot.World;
import h05.core.BaseRobot;
import h05.core.Item;
import h05.worlds.collecting.items.trash.Trash;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class CollectingRobot extends BaseRobot {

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
    }

    /**
     * Determines whether a given item is safe to pick up.
     * An item is considered safe if the following conditions hold:
     * - If it does implement Dangerous, warningLevel does not exceed 1.
     * - It is of type {@link Trash}.
     *
     * @param item the item to evaluate
     * @return {@code true} if the item can safely be added to the backpack;
     * {@code false} otherwise
     */
    @StudentImplementationRequired
    private boolean isItemSafeToPick(Item item) {
        return false;
    }

    @StudentImplementationRequired
    public void collect() {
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
