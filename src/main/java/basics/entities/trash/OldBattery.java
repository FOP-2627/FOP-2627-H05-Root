package basics.entities.trash;

public class OldBattery extends Trash implements Poisonous, Recyclable {

    public OldBattery(int x, int y) {
        super(x, y);
    }

    public String getMaterial() {
        return "Heavy Metals";
    }

    @Override
    public void poison() {

    }

    @Override
    public int getWeight() {
        return 1;
    }
}
