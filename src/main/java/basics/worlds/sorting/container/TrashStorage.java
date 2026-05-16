package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Represents an abstract base class for all trash storage containers.
 * Defines the core contract for checking accepted waste types and managing container identification.
 */
@DoNotTouch
public abstract class TrashStorage extends Item {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public TrashStorage(int x, int y) {
        super(x, y);
    }

    /**
     * Checks whether this storage container accepts the specified trash item.
     *
     * @param trash the trash item to be checked for acceptance
     * @return true if the trash is compatible with this container, false otherwise
     */
    public abstract boolean accepts(Trash trash);

    /**
     * Retrieves the storage family category this container belongs to.
     *
     * @return the StorageFamily type of this container
     */
    public abstract StorageFamily getFamily();

    /**
     * Attempts to add an item to the storage.
     *
     * @param item the item to be added
     * @return true if the item was successfully added, false otherwise
     */
    public abstract boolean add(Item item);
}
