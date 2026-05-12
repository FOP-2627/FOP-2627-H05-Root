package basics.entities.recycling;

import basics.entities.trash.Bottle;
import basics.entities.trash.ChemicalWaste;
import basics.entities.trash.Recyclable;
import basics.entities.trash.Trash;

public class BlueContainer extends TrashContainer{

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    public BlueContainer(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean accepts(Trash trash){
        return trash instanceof Recyclable && !(trash instanceof Bottle) && !(trash instanceof ChemicalWaste);
    }

    @Override
    public StorageFamily getFamily() {
        return StorageFamily.BLUE_TRASH_CONTAINER;
    }

    @Override
    public boolean isReadyForRecycling() {
        return false;
    }
}
