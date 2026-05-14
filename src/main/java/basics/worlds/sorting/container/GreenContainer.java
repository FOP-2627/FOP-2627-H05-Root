package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import basics.worlds.collecting.items.trash.types.Recyclable;
import basics.worlds.collecting.items.trash.types.RecyclingType;

public class GreenContainer extends TrashStorage {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public GreenContainer(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean accepts(Trash trash){
        if(trash instanceof Recyclable item){
            return item.getRecyclingType() == RecyclingType.PAPER;
        } else return false;
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.GREEN_TRASH_CONTAINER;
    }

    @Override
    public boolean add(Item item) {
        return false;
    }
}
