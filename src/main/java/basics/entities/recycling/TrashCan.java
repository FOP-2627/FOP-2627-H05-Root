package basics.entities.recycling;

import basics.entities.ChemicalWaste;
import basics.entities.Item;
import basics.entities.Trash;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

public class TrashCan extends TrashStorage{

    private final Item[] content;
    private int lastFreeIdx;

    public TrashCan(){
        super(0, 0);
        this.content = new Trash[5];
        this.lastFreeIdx = 0;
    }
    public TrashCan(int x, int y, int sizeOfCan){
        super(x, y);
        this.content = new Trash[sizeOfCan];
        this.lastFreeIdx = 0;
    }

    @Override
    public boolean accepts(Trash trash) {
        return !(trash instanceof ChemicalWaste);
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.TRASH_CAN;
    }

    @Override
    public boolean add(Item item) {
        if(lastFreeIdx < content.length){
            content[lastFreeIdx++] = item;
            return true;
        }
        else return false;
    }

    @Override
    public boolean remove(Item item) {
        if(lastFreeIdx == 0) return false;

        content[lastFreeIdx--] = null;
        return true;
    }

    @Override
    public Item[] getItems() {
        return content;
    }

    @Override
    public int getCapacity() {
        return content.length;
    }
}
