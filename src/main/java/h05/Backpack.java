package h05;

public interface Backpack {
    int maxSpace = 5;

    default boolean isFull(Item[] items){
        return items.length >= maxSpace && items[maxSpace-1] != null;
    }

    void collect();
    void removeItem(Item item);

}
