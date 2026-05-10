package basics.drawingManagers;

import basics.entities.recycling.*;
import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.Objects;

public class ContainerDrawing extends FamilyBasedDrawing<TrashStorage, StorageFamily> {

    public ContainerDrawing() {
        super(StorageFamily.values());
    }

    @Override
    protected StorageFamily getFamily(TrashStorage entity) {
        return entity.getFamily();
    }

    @Override
    protected String getPath(StorageFamily family) {
        return switch (family) {
            case BLUE_TRASH_CONTAINER   -> "/containers/blue_container_optimized.svg";
            case BROWN_TRASH_CONTAINER  -> "/containers/brown_container_optimized.svg";
            case GREEN_TRASH_CONTAINER  -> "/containers/green_container.svg";
            case TRASH_CAN              -> "/containers/trash_can.svg";
            case BIO_HAZARD_CONTAINER   -> "/containers/nuclear_waste_optimized.svg";
        };
    }
}
