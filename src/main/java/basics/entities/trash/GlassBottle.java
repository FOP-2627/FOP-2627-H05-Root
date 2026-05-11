package basics.entities.trash;

public class GlassBottle extends Bottle{
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public GlassBottle(int x, int y) {
        super(x, y);
    }

    @Override
    public String getMaterial() {
        return "Glass";
    }

    @Override
    public int getWeight() {
        return 1;
    }
}
