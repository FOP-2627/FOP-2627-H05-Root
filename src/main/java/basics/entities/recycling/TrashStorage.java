package basics.entities.recycling;

import basics.entities.Item;
import basics.entities.trash.Trash;

public abstract class TrashStorage extends Item implements Storage{
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public TrashStorage(int x, int y) {
        super(x, y);
    }

    public abstract boolean accepts(Trash trash);

    public abstract StorageFamily getFamily();
}
