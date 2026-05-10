package basics.entities;

import fopbot.FieldEntity;

public class Item extends FieldEntity {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Item(int x, int y) {
        super(x, y);
    }
}
