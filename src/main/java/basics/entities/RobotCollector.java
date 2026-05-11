package basics.entities;

import basics.entities.trash.*;
import fopbot.Direction;
import fopbot.FieldEntity;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.Forbidden;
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

            Item newItem = (Item) World.getGlobalWorld().getField(this.getX(), this.getY()).getEntities().getFirst();
            add(newItem);
        }
    }

    @Override
    public int getCurrentWeight() {
        int res = 0;

        for(int i = 0; i < items.length; i++){
            if(items[i] instanceof Collectible item){
                res += item.getWeight();
            }
        }

        return res;
    }

    @StudentImplementationRequired
    private boolean isThatSave(FieldEntity entity){
        if(entity instanceof OldBattery){
            return true;
        }
        if(entity instanceof Flammable && hasChemicalNearby(entity.getX(), entity.getY())){
            return false;
        }
        if(!(entity instanceof Collectible item)){
            return false;
        }
        if(entity instanceof Poisonous){
            return false;
        }
        if(!canCarry(item)){
            System.out.println("Its no more space in my backpack !");
        }
        return canCarry(item);
    }

    private boolean hasChemicalNearby(int x, int y){
        int maxWidth = World.getWidth();
        int maxHeight = World.getWidth();

        for(int dy = -1; dy <= 1; dy++){
            for(int dx = -1; dx <= 1; dx++){
                if(dx == 0 && dy == 0){
                    continue;
                }

                int targetX = x + dx;
                int targetY = y + dy;

                if(targetX >= 0 && targetX < maxWidth && targetY >= 0 && targetY < maxHeight){
                    Item item = getItemOnGivenField(targetX, targetY);

                    if(item instanceof ChemicalWaste){
                        System.out.println("Chemical waste was found and its paper nearby !");
                        return true;
                    }
                }
            }
        }

        return false;
    }
    private Item getItemOnGivenField(int x, int y){
        List<FieldEntity> items = World.getGlobalWorld().getField(x, y).getEntities();
        if(items.isEmpty()){
            return null;
        }

        if(items.getFirst() instanceof Item item){
            return item;
        }

        return null;
    }

    private void reorderItems(int idx){
        while(idx < items.length - 1 && items[idx + 1] != null){
            items[idx] = items[idx + 1];
            idx++;
        }
    }

    @Forbidden("System.arraycopy")
    private void extendBackpack(){
        Item[] tmp = new Item[items.length + 1];

        System.arraycopy(items, 0, tmp, 0, items.length);

        items = tmp;
    }

    @Override
    public boolean add(Item item) {

        extendBackpack();
        items[items.length - 1] = item;
        World.getGlobalWorld().removeFieldEntity(item);

        return true;
    }

    @Override
    public boolean remove(Item item) {
        for(int i = 0; i < items.length; i++){
            if(item == items[i]){
                items[i] = null;
                reorderItems(i);
                return true;
            }
        }

        return false;
    }

    @Override
    public Item[] getItems() {
        return items;
    }

    @Override
    public int getCapacity() {
        return items.length;
    }
}
