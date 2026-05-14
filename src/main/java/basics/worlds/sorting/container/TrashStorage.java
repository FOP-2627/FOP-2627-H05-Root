package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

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

    public abstract boolean accepts(Trash trash);

    public abstract StorageFamily getFamily();

    public abstract boolean add(Item item);
}
