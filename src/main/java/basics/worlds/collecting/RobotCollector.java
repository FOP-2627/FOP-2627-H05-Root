package basics.worlds.collecting;

import basics.core.Item;
import basics.core.MyRobot;
import basics.core.Backpack;
import basics.entities.trash.*;
import fopbot.Direction;
import fopbot.FieldEntity;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.Forbidden;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.List;

public class RobotCollector extends MyRobot implements Backpack {

    private Item[] items;

    /**
     * Constructs a new RobotCollector at the specified position facing the given direction.
     *
     * @param x the initial x-coordinate of the robot
     * @param y the initial y-coordinate of the robot
     * @param direction the initial direction the robot is facing
     */
    @DoNotTouch
    public RobotCollector(int x, int y, Direction direction) {
        super(x, y, direction);

        items = new Item[0];
    }

    /**
     * Constructs a new RobotCollector at the specified position facing RIGHT.
     *
     * @param x the initial x-coordinate of the robot
     * @param y the initial y-coordinate of the robot
     */
    @DoNotTouch
    public RobotCollector(int x, int y) {
        super(x, y, Direction.RIGHT);

        items = new Item[0];
    }

    /**
     * Scans all entities on the robot's current field and collects those that pass the safety check defined in isThatSave(FieldEntity).
     * Unsafe or non-collectible entities are silently skipped.
     */
    @DoNotTouch
    public void collectIfSave(){
        List<FieldEntity> myPos = World.getGlobalWorld().getField(getX(), getY()).getEntities();

        for(FieldEntity entity : myPos){
            if(!isThatSave(entity)){
                continue;
            }

            add((Item) entity);
        }
    }

    /**
     * Returns the total weight of all items currently stored in the backpack.
     * Only items that implement Collectible and therefore have a defined weight are included in the calculation.
     *
     * @return the sum of weights of all Collectible items in the backpack
     */
    @StudentImplementationRequired
    @Override
    public int getCurrentWeight() {
        int res = 0;

        for (Item value : items) {
            if (value instanceof Collectible item) {
                res += item.getWeight();
            }
        }

        return res;
    }

    /**
     * Determines whether a given field entity is safe to pick up and store in the backpack.
     *
     * <p>An entity is considered safe if all the following conditions hold:
     * <ul>
     *   <li>it implements {@link Collectible}</li>
     *   <li>it does not implement {@link Poisonous}</li>
     *   <li>it is not {@link Flammable} while {@link ChemicalWaste} is present in an adjacent field</li>
     *   <li>carrying it would not exceed the backpack's weight limit</li>
     * </ul>
     *
     * @param entity the field entity to evaluate
     * @return {@code true} if the entity can safely be added to the backpack;
     *         {@code false} otherwise
     */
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

        boolean doesItFits = canCarry(item);
        if(!doesItFits){
            System.out.println("Its no more space in my backpack !");
        }
        return doesItFits;
    }

    /**
     * Checks whether a ChemicalWaste entity is present in any of the eight fields adjacent to the given position.
     * Fields outside world boundaries are skipped.
     *
     * @param x the x-coordinate of the position to check around
     * @param y the y-coordinate of the position to check around
     * @return true if at least one neighboring field contains ChemicalWaste; false otherwise
     */
    @StudentImplementationRequired
    private boolean hasChemicalNearby(int x, int y){
        int maxWidth = World.getWidth();
        int maxHeight = World.getHeight();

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

    /**
     * Returns the first Item found on the specified field,
     * or null if the field is empty or contains no Item instances.
     *
     * @param x the x-coordinate of the field to inspect
     * @param y the y-coordinate of the field to inspect
     * @return the first Item on the field, or null if none is present
     */
    @DoNotTouch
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

    /**
     * Shifts all non-null items one position to the left starting from idx, closing the gap left by a removed element.
     * @param idx the index of the removed slot to fill.
     */
    @DoNotTouch
    private void reorderItems(int idx){
        while(idx < items.length - 1 && items[idx + 1] != null){
            items[idx] = items[idx + 1];
            idx++;
        }
    }

    /**
     * Grows the internal items array by one slot, preserving all existing elements.
     */
    @StudentImplementationRequired
    @Forbidden("System.arraycopy")
    private void extendBackpack(){
        Item[] tmp = new Item[items.length + 1];

        for(int i = 0; i < items.length; i++){
            tmp[i] = items[i];
        }

        items = tmp;
    }

    /**
     * Appends the given item to the backpack and removes it from the world.
     * The internal array is extended by one slot before insertion.
     *
     * @param item the item to add; must already exist as a field entity in the world
     * @return true always, indicating the item was successfully added
     */
    @DoNotTouch
    @Override
    public boolean add(Item item) {

        extendBackpack();
        items[items.length - 1] = item;
        World.getGlobalWorld().removeFieldEntity(item);

        return true;
    }

    /**
     * Removes the first occurrence of the given item from the backpack and closes the resulting gap by shifting subsequent elements left.
     *
     * @param item the item to remove
     * @return true if the item was found and removed; false otherwise
     */
    @DoNotTouch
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

    /**
     * Returns the internal array of items currently stored in the backpack.
     * The array may contain null slots if items have been removed.
     *
     * @return the items array; never null
     */
    @DoNotTouch
    @Override
    public Item[] getItems() {
        return items;
    }

    /**
     * Returns the current capacity of the backpack, i.e. the length of the internal items array.
     * Capacity grows dynamically as items are added.
     *
     * @return the current number of slots in the backpack
     */
    @DoNotTouch
    @Override
    public int getCapacity() {
        return items.length;
    }
}
