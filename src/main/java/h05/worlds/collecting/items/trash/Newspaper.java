package h05.worlds.collecting.items.trash;

import h05.worlds.collecting.items.trash.types.Recyclable;
import h05.worlds.collecting.items.trash.types.RecyclingType;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public class Newspaper extends Trash implements Recyclable {

    public Newspaper(int x, int y) {
        super(x, y);
    }

    @StudentCreationRequired
    @Override
    public int getWeight() {
        return 1;
    }

    @StudentCreationRequired
    @Override
    public RecyclingType getRecyclingType() {
        return RecyclingType.PAPER;
    }
}
