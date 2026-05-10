package basics.entities.recycling;


import basics.entities.Item;

public interface Storage {
    boolean add(Item item);
    boolean remove(Item item);

    Item[] getItems();

    int getCapacity();

    default boolean ifFull(){
        return getItems().length >= getCapacity();
    }
}
