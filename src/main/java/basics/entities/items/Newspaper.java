package basics.entities.items;

public class Newspaper extends Trash implements Flammable, Recyclable {


    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Newspaper(int x, int y) {
        super(x, y);
    }

    @Override
    public void burnDown() {

    }

    @Override
    public String getMaterial() {
        return "Paper";
    }

    @Override
    public int getWeight() {
        return 0;
    }
}
