package basics.core;

import basics.worlds.collecting.items.trash.Collectible;
import basics.worlds.collecting.items.trash.Trash;

public interface Backpack{
    int MAX_WEIGHT_CAPACITY = 42;

    default int getCurrentWeight() {
        int totalWeight = 0;

        for(Item item : getItems()){
            if(item instanceof Collectible collectible)
                totalWeight += collectible.getWeight();
        }

        return totalWeight;
    }

    default boolean hasWeightCapacityFor(Item... items){
        int totalWeight = 0;

        for(Item item : items){
            if(item instanceof Collectible collectible)
                totalWeight += collectible.getWeight();
        }

        return getCurrentWeight() + totalWeight <= MAX_WEIGHT_CAPACITY;
    }


    boolean addItems(Item... items);

    /**
     * removes a specific item from the array.
     *
     * @param item the item to remove
     * @return an array without the provided item
     */
    boolean remove(Item item);

    Item[] getItems();
}
