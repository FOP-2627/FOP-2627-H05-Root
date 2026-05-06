package h05;

import fopbot.Direction;
import fopbot.World;

import java.util.Arrays;

public class GarbageCollector extends MyRobot implements Backpack{

    Item[] items = new Item[0];

    public GarbageCollector(int x, int y, Direction direction, int coins) {
        super(x, y, direction, coins);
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

    @Override
    public void removeItem(Item item) {

    }

    private void extendBackpack(){
        Item[] tmp = new Item[items.length + 1];
        for(int i = 0; i < items.length; i++){
            tmp[i] = items[i];
        }
        items = tmp;
    }
}
