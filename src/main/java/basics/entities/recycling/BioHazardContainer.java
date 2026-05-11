package basics.entities.recycling;

import basics.entities.Item;
import basics.entities.trash.Poisonous;
import basics.entities.trash.Trash;

public class BioHazardContainer extends TrashStorage {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public BioHazardContainer(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean accepts(Trash trash) {
        return trash instanceof Poisonous;
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.BIO_HAZARD_CONTAINER;
    }

    @Override
    public boolean add(Item item) {
        return false;
    }

    @Override
    public boolean remove(Item item) {
        return false;
    }

    @Override
    public Item[] getItems() {
        return new Item[0];
    }

    @Override
    public int getCapacity() {
        return 0;
    }
}
