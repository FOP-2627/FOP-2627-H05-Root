package basics.drawingManagers;

import basics.entities.recycling.*;
import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.Objects;

public class ContainerDrawing extends SvgBasedDrawing<TrashStorage> {


    public ContainerDrawing() {
        super(StorageFamily.values().length);
    }

    @Override
    protected Image getCurrentDrawingImage(TrashStorage entity) {
        return getImage(entity.getFamily().ordinal());
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends TrashStorage> context) {
        for (StorageFamily family : StorageFamily.values()) {
            String path = getPathForFamily(family);
            Image image = PaintUtils.loadFieldImage(
                Objects.requireNonNull(
                    getClass().getResourceAsStream(path),
                    "Resource not found: " + path
                ),
                0,      // Direction - UP
                targetSize          // scale to the actual size of a field
            );
            setImage(family.ordinal(), image);
        }
    }

    private String getPathForFamily(StorageFamily family) {
        return switch (family) {
            case BLUE_TRASH_CONTAINER   -> "/containers/blue_container_optimized.svg";
            case BROWN_TRASH_CONTAINER  -> "/containers/brown_container_optimized.svg";
            case GREEN_TRASH_CONTAINER  -> "/containers/green_container.svg";
            case TRASH_CAN              -> "/containers/trash_can.svg";
            case BIO_HAZARD_CONTAINER   -> "/containers/nuclear_waste_optimized.svg";
        };
    }
}
