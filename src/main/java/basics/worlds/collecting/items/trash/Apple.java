package basics.worlds.collecting.items.trash;

import basics.worlds.collecting.items.trash.types.Recyclable;
import basics.worlds.collecting.items.trash.types.RecyclingType;

public class Apple extends Trash implements Recyclable {
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Apple(int x, int y) {
        super(x, y);
    }

    @Override
    public int getWeight() {
        return 3;
    }

    @Override
    public RecyclingType getRecyclingType() {
        return RecyclingType.BIO;
    }
}
