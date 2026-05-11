package basics.entities.recycling;

import basics.entities.trash.GlassBottle;
import basics.entities.trash.Trash;

public class GreenContainer extends TrashContainer{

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
        return trash instanceof GlassBottle;
    }

    @Override
    public boolean isReadyForRecycling() {
        return false;
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.GREEN_TRASH_CONTAINER;
    }
}
