package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.types.Dangerous;
import basics.worlds.collecting.items.trash.Trash;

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

    @Override
    public boolean accepts(Trash trash) {
        return trash instanceof Dangerous;
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.HAZARD_CONTAINER;
    }

    @Override
    public boolean add(Item item) {
        return false;
    }
}
