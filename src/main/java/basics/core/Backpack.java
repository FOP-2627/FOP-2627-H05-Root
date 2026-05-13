package basics.core;

import basics.entities.items.Collectible;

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

    boolean addItem(Item... items);

    boolean remove();

    Item[] getItems();
}
