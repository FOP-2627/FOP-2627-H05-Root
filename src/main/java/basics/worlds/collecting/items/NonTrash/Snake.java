package basics.worlds.collecting.items.NonTrash;

import basics.core.Item;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

@DoNotTouch
public class Snake extends Item {
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Snake(int x, int y) {
        super(x, y);
    }
}
