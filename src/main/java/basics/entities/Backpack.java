package basics.entities;

public interface Backpack {
    int MAX_SPACE = 42;

    default boolean isFull(Item[] items){
        return
            (items.length >= MAX_SPACE)
                &&
            (items[MAX_SPACE-1] != null);
    }

    void collect();

    void removeItem(Item item);
    void removeItem(int idx);
}
