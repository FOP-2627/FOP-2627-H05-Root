package basics.entities;

import fopbot.Direction;

public class SortingRobot extends MyRobot implements Backpack{

    public SortingRobot(int x, int y, Direction direction, int coins) {
        super(x, y, direction, coins);
    }

    @Override
    public void collectIfSave() {

    }

    @Override
    public void removeItem(Item item) {

    }

    @Override
    public void removeItem(int idx) {

    }

    @Override
    public boolean add(Item item) {
        return false;
    }

    @Override
    public boolean remove(Item item) {
        return false;
    }

    @Override
    public Item[] getItems() {
        return new Item[0];
    }

    @Override
    public int getCapacity() {
        return 0;
    }
}
