package basics.entities.trash;

public class PlasticBottle extends Bottle{


    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public PlasticBottle(int x, int y) {
        super(x, y);
    }

    @Override
    public int getID() {
        return 0;
    }

    @Override
    public String getMaterial() {
        return "Plastic";
    }
}
