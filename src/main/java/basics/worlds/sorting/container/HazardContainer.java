package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import basics.worlds.collecting.items.trash.types.Dangerous;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A specialized container designed specifically for hazardous or dangerous waste materials.
 */
public class HazardContainer extends TrashStorage {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public HazardContainer(int x, int y) {
        super(x, y);
    }

    @StudentImplementationRequired
    @Override
    public boolean accepts(Trash trash) {
        return trash instanceof Dangerous;
    }

    /**
     * Returns the specific family type for this container.
     *
     * @return {@link StorageFamily#HAZARD_CONTAINER}
     */
    @DoNotTouch
    @Override
    public StorageFamily getFamily() {
        return StorageFamily.HAZARD_CONTAINER;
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
