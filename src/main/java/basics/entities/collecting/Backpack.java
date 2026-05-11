package basics.entities.collecting;

import basics.entities.recycling.Storage;
import basics.entities.trash.Collectible;

public interface Backpack extends Storage {
    int MAX_LIFTING_CAPACITY = 42;

    default boolean canCarry(Collectible itemToPick){
        if(itemToPick instanceof Collectible item){
            return getCurrentWeight() + item.getWeight()  <= MAX_LIFTING_CAPACITY;
        }

        // light items are always pickable
        return true;
    }

    void collectIfSave();
    int getCurrentWeight();
}
