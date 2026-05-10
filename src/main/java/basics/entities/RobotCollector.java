package basics.entities;

import fopbot.Direction;
import fopbot.World;

import java.util.Arrays;

public class RobotCollector extends MyRobot implements Backpack {

    private Item[] items;

    public RobotCollector(int x, int y, Direction direction) {
        super(x, y, direction, 0);

        items = new Item[0];
    }

    public RobotCollector(int x, int y) {
        super(x, y, Direction.RIGHT, 0);

        items = new Item[0];
    }


    @Override
    public void collect() {
        if(World.getGlobalWorld().getField(this.getX(), this.getY()).getEntities().getFirst() instanceof Item){
            extendBackpack();
            items[items.length-1] = (Item) World.getGlobalWorld().getField(this.getX(), this.getY()).getEntities().getFirst();
        }
        World.getGlobalWorld().removeFieldEntity(this.getX(), this.getY(), Item.class);

        System.out.println(Arrays.toString(items));
    }

    public void collectIfSave(){

        collect();
    }

    @Override
    public void removeItem(Item item) {
        for(int i = 0; i < items.length; i++){
            if(item == items[i]){
                items[i] = null;
                reorderItems(i);
                break;
            }
        }
    }

    @Override
    public void removeItem(int idx) {
        items[idx] = null;

        reorderItems(idx);
    }

    private void reorderItems(int idx){
        while(idx < items.length - 1 && items[ idx+1 ] != null){
            items[idx] = items[idx++];
        }
    }

    private void extendBackpack(){
        Item[] tmp = new Item[items.length + 1];

        for(int i = 0; i < items.length; i++){
            tmp[i] = items[i];
        }

        items = tmp;
    }

    private void efficientExtendBackpack(){
        Item[] tmp = new Item[items.length * 2];

        System.arraycopy(items, 0, tmp, 0, items.length);

        items = tmp;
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
