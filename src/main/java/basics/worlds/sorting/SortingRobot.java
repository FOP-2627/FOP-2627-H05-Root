package basics.worlds.sorting;

import basics.core.Backpack;
import basics.core.BaseRobot;
import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import basics.worlds.sorting.container.TrashStorage;
import fopbot.Direction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A robot that carries a backpack of pre-collected trash items and sorts them
 * into the correct recycling containers placed in the world.
 */
public class SortingRobot extends BaseRobot implements Backpack {

    // Storage space inside the backpack. Belongs to a specific robot
    private Item[] backpack;

    public SortingRobot(int x, int y, Direction direction) {
        super(x, y, direction);
        backpack = new Item[0];
    }

    /**
     * Attempts to add items to the backpack if the weight capacity allows it.
     *
     * @param items the items to be placed into the backpack
     * @return true if there is enough capacity and items are added, false otherwise
     */
    @StudentImplementationRequired
    @Override
    public boolean addItems(Item... items) {
        if (hasWeightCapacityFor(items)) {
            this.backpack = items;
            return true;
        } else return false;
    }

    /**
     * Removes the specified item from the backpack, shifting subsequent elements
     * to fill the gap, and shrinks the backpack size if successful.
     *
     * @param item the item to be removed
     * @return true if the item was found and removed, false if it wasn't in the backpack
     */
    @DoNotTouch
    @Override
    public boolean remove(Item item) {
        boolean found = false;
        if (backpack[backpack.length - 1] == item) {
            found = true;
        } else {
            for (int i = 0; i < backpack.length - 1; i++) {
                if (backpack[i] == item)
                    found = true;

                if (found)
                    backpack[i] = backpack[i + 1];

            }
        }

        if (found) {
            shrinkBackpack();
            return true;
        } else return false;
    }

    /**
     * Returns the current state of the backpack.
     *
     * @return an array of items currently held by the robot, including null elements
     */
    @DoNotTouch
    @Override
    public Item[] getItems() {
        return backpack;
    }


    /**
     * Shrinks the Backpack by one slot. The Last item gets lost.
     */
    @DoNotTouch
    private void shrinkBackpack() {
        Item[] tmp = new Item[backpack.length - 1];

        for (int i = 0; i < tmp.length; i++) {
            tmp[i] = backpack[i];
        }

        backpack = tmp;
    }

    /**
     * Returns true if every slot in the backpack is null,
     * indicating that all items have been successfully sorted.
     *
     * @return true if no items remain in the backpack; false otherwise
     */
    @DoNotTouch
    public boolean isBackpackEmpty() {
        for (Item item : backpack) {
            if (item != null) {
                return false;
            }
        }
        return true;
    }

    /**
     * If in front of a container, this method deposits all matching trash into the container..
     * The first Item removed is the last item added.
     */
    @DoNotTouch
    public void sortInto() {
        for (int i = backpack.length - 1; i >= 0; i--) {
            Item item = backpack[i];

            if (scanItemInFront() instanceof TrashStorage container) {
                if (isCorrectContainer(item, container)) {
                    container.add(item);
                    remove(item);
                    System.out.println("Put " + item.getTypeName() + " into " + container.getClass().getSimpleName());
                }
            }
        }
    }

    /**
     * Determines whether the given item can be disposed of in the specified container.
     *
     * @param item      the item being checked for compatibility with the container
     * @param container the target container for disposing of the item
     * @return true if the item can be disposed of in this container, false otherwise
     */
    @StudentImplementationRequired
    private boolean isCorrectContainer(Item item, TrashStorage container) {
        return item instanceof Trash trash && container.accepts(trash);
    }

    /**
     * Navigates the robot to the field directly in front of the given container, then turns to face it.
     *
     * @param storage the target container to navigate to
     */
    @DoNotTouch
    public void goToContainer(TrashStorage storage) {
        int targetX = storage.getX();
        int targetY = storage.getY() - 1;

        if (getX() < targetX) {
            faceInGivenDirection(Direction.RIGHT);
        } else if (getX() > targetX) {
            faceInGivenDirection(Direction.LEFT);
        }

        while (getX() != targetX) {
            move();
        }

        if (getY() < targetY) {
            faceInGivenDirection(Direction.UP);
        } else if (getY() > targetY) {
            faceInGivenDirection(Direction.DOWN);
        }
        while (getY() != targetY) {
            move();
        }

        faceInGivenDirection(Direction.UP);
    }
}
