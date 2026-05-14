package basics.worlds.collecting.items.trash;

import basics.core.Item;

public abstract class Trash extends Item {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Trash(int x, int y) {
        super(x, y);
    }

    public abstract int getWeight();
}
