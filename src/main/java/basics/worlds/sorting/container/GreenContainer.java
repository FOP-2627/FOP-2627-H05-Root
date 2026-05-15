package basics.worlds.sorting.container;

import basics.core.Item;
import basics.worlds.collecting.items.trash.Trash;
import basics.worlds.collecting.items.trash.types.Recyclable;
import basics.worlds.collecting.items.trash.types.RecyclingType;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class GreenContainer extends TrashStorage {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public GreenContainer(int x, int y) {
        super(x, y);
    }

    @StudentImplementationRequired
    @Override
    public boolean accepts(Trash trash){
        if(trash instanceof Recyclable item){
            return item.getRecyclingType() == RecyclingType.PAPER;
        } else return false;
    }

    @DoNotTouch
    @Override
    public StorageFamily getFamily() {
        return StorageFamily.GREEN_TRASH_CONTAINER;
    }

    @DoNotTouch
    @Override
    public boolean add(Item item) {
        return false;
    }
}
