package basics.entities.items;

public class Banana extends Trash implements Compostable{
    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public Banana(int x, int y) {
        super(x, y);
    }

    @Override
    public String getUseCase() {
        return "";
    }


    @Override
    public int getWeight() {
        return 3;
    }
}
