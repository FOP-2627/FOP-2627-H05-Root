package basics.entities.recycling;

import basics.entities.trash.Compostable;
import basics.entities.trash.Trash;

public class BrownContainer extends TrashContainer{

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public BrownContainer(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean accepts(Trash trash){
        return trash instanceof Compostable;
    }

    @Override
    public boolean isReadyForRecycling() {
        return false;
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.BROWN_TRASH_CONTAINER;
    }
}
