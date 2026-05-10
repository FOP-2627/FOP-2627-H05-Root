package basics.entities;

import basics.entities.trash.Collectible;
import basics.entities.trash.OldBattery;
import basics.entities.trash.Poisonous;
import fopbot.Direction;
import fopbot.FieldEntity;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Arrays;
import java.util.List;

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

    public void collectIfSave(){
        List<FieldEntity> myPos = World.getGlobalWorld().getField(getX(), getY()).getEntities();

        for(FieldEntity entity : myPos){
            if(!isThatSave(entity)){
                continue;
            }

            extendBackpack();
            Item newItem = (Item) World.getGlobalWorld().getField(this.getX(), this.getY()).getEntities().getFirst();
            items[items.length - 1] = newItem;
            World.getGlobalWorld().removeFieldEntity(newItem);
        }
    }

    @StudentImplementationRequired
    private boolean isThatSave(FieldEntity entity){
        if(entity instanceof OldBattery){
            return true;
        }
        if(!(entity instanceof Collectible)){
            return false;
        }
        if(entity instanceof Poisonous){
            return false;
        }

        return true;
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
