package basics.entities.recycling;

public class BlueContainer extends TrashContainer{

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public BlueContainer(int x, int y) {
        super(x, y);
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.BLUE_TRASH_CONTAINER;
    }

    @Override
    public boolean isReadyForRecycling() {
        return false;
    }
}
