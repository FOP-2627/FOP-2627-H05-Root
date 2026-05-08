package basics.entities.trash;

public abstract class Bottle extends Trash implements Collectible, Recyclable  {
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Bottle(int x, int y) {
        super(x, y);
    }
}
