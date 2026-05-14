package basics.worlds.collecting.items.trash;

import basics.worlds.collecting.items.trash.types.Recyclable;
import basics.worlds.collecting.items.trash.types.RecyclingType;

public class Newspaper extends Trash implements Recyclable {

    public Newspaper(int x, int y) {
        super(x, y);
    }

    @Override
    public int getWeight() {
        return 1;
    }

    @Override
    public RecyclingType getRecyclingType() {
        return RecyclingType.PAPER;
    }
}
