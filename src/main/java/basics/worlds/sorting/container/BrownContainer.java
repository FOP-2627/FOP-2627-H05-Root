package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import basics.worlds.collecting.items.trash.types.Recyclable;
import basics.worlds.collecting.items.trash.types.RecyclingType;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A specialized container designed specifically for organic or bio-waste materials.
 */
public class BrownContainer extends TrashStorage {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public BrownContainer(int x, int y) {
        super(x, y);
    }

    @StudentImplementationRequired
    @Override
    public boolean accepts(Trash trash) {
        if (trash instanceof Recyclable item) {
            return item.getRecyclingType() == RecyclingType.BIO;
        } else return false;
    }

    /**
     * Returns the specific family type for this container.
     *
     * @return {@link StorageFamily#BROWN_TRASH_CONTAINER}
     */
    @DoNotTouch
    @Override
    public StorageFamily getFamily() {
        return StorageFamily.BROWN_TRASH_CONTAINER;
    }

    /**
     * Attempts to add an item. Currently defaults to rejecting all additions directly.
     *
     * @param item the item to add
     * @return always false in the current implementation
     */
    @DoNotTouch
    @Override
    public boolean add(Item item) {
        return false;
    }
}
