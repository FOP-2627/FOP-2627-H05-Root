package basics.entities.trash;

public class ChemicalWaste extends Trash implements Poisonous, Flammable, Recyclable {
    public ChemicalWaste(int x, int y) {
        super(x, y);
    }

    @Override
    public void poison() {

    }

    @Override
    public void burnDown() {

    }

    @Override
    public String getMaterial() {
        return "Oil";
    }

    @Override
    public int getID() {
        return 0;
    }
}
