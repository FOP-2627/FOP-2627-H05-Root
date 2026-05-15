package basics.worlds.collecting.items.trash;

import basics.worlds.collecting.items.trash.types.Flammable;

public class Petrol extends Trash implements Flammable {
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Petrol(int x, int y) {
        super(x, y);
    }

    @Override
    public int getWeight() {
        return 5;
    }

    @Override
    public int getWarningLevel() {
        return 2;
    }
}
