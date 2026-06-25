package h05.worlds.collecting.items.trash;

import h05.worlds.collecting.items.trash.types.Flammable;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public class Petrol extends Trash implements Flammable {
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    @DoNotTouch
    public Petrol(int x, int y) {
        super(x, y);
    }

    @StudentCreationRequired
    @Override
    public int getWeight() {
        return 5;
    }

    @StudentCreationRequired
    @Override
    public int getWarningLevel() {
        return 2;
    }
}
