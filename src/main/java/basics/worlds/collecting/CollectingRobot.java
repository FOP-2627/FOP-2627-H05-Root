package basics.worlds.collecting;

import basics.core.GrippingArm;
import basics.core.Item;
import basics.core.BaseRobot;
import basics.core.Backpack;
import basics.entities.items.*;
import fopbot.Direction;
import fopbot.FieldEntity;
import fopbot.World;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.List;

public class CollectingRobot extends BaseRobot implements Backpack, GrippingArm {

    private Item[] backpack;

    /**
     * Constructs a new RobotCollector at the specified position facing the given direction.
     *
     * @param x the initial x-coordinate of the robot
     * @param y the initial y-coordinate of the robot
     * @param direction the initial direction the robot is facing
     */
    @DoNotTouch
    public CollectingRobot(int x, int y, Direction direction) {
        super(x, y, direction);

        backpack = new Item[0];
    }

    /**
     * Constructs a new RobotCollector at the specified position facing RIGHT.
     *
     * @param x the initial x-coordinate of the robot
     * @param y the initial y-coordinate of the robot
     */
    @DoNotTouch
    public CollectingRobot(int x, int y) {
        super(x, y, Direction.RIGHT);

        backpack = new Item[0];
    }

    /**
     * Scans all entities on the robot's current field and collects those that pass the safety check defined in isThatSave(FieldEntity).
     * Unsafe or non-collectible entities are silently skipped. Removes the item from the world.
     */
    @Override
    public void collect(){
        Item item = scanItemOnCurrentField();

        if(isItSave(item)){
            addItem(item);
        }
    }

    /**
     * Appends the given items as array to the backpack.
     * The internal array is extended by one slot before insertion.
     *
     * @param items the items to add as an array; must already exist as a field entity in the world
     * @return true always, indicating the item was successfully added
     */
    @DoNotTouch
    @Override
    public boolean addItem(Item... items) {
        int length = backpack.length;

        if(hasWeightCapacityFor(items)) {
            extendBackpack(items.length);

            for (int i = 0; i < items.length; i++) {
                backpack[length + i] = items[i];
                World.getGlobalWorld().removeFieldEntity(items[i]);
                System.out.println(getCurrentWeight());
            }

            return true;
        } else return false;
    }

    /**
     * Extends the backpack array by the number of items being added
     * @param amountOfNewItems the number of additional slots to create
     * @return a new extended backpack array
     */
    private void extendBackpack(int amountOfNewItems){
        Item[] tmp = new Item[backpack.length + amountOfNewItems];

        for(int i = 0; i < backpack.length; i++){
            tmp[i] = backpack[i];
        }

        backpack = tmp;
    }

    /**
     * Removes the first occurrence of the given item from the backpack and closes the resulting gap by shifting subsequent elements left.
     *
     * @return true if the item was found and removed; false otherwise
     */
    @DoNotTouch
    @Override
    public boolean remove() {
        return false;
    }

    @Override
    public Item[] getItems() {
        return backpack;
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
    @DoNotTouch
    private boolean isItSave(FieldEntity entity){
        if(entity instanceof Flammable && hasChemicalNearby(entity.getX(), entity.getY())){
            return false;
        }
        if(!(entity instanceof Collectible item)){
            return false;
        }
        if(entity instanceof Poisonous){
            return false;
        }

        return true;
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
        while(idx < backpack.length - 1 && backpack[idx + 1] != null){
            backpack[idx] = backpack[idx + 1];
            idx++;
        }
    }
}
