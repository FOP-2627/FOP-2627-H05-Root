package basics.entities;

import basics.entities.recycling.Storage;

public interface Backpack extends Storage {
    int MAX_SPACE = 42;

    default boolean isFull(Item[] items){
        return
            (items.length >= MAX_SPACE)
                &&
            (items[MAX_SPACE-1] != null);
    }

    void collectIfSave();

    void removeItem(Item item);
    void removeItem(int idx);
}
