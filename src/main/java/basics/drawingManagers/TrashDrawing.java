package basics.drawingManagers;

import basics.entities.racing.TrackFamily;
import basics.entities.trash.*;
import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.Objects;

public class TrashDrawing extends SvgBasedDrawing<Trash> {

    private enum TrashRenderType {
        APPLE(0, "/trash/apple.svg"),
        BANANA(1, "/trash/banana.svg"),
        CHEMICAL_WASTE(2, "/trash/chemical_waste.svg"),
        GLASS_BOTTLE(3, "/trash/glass_bottle.svg"),
        NEWSPAPER(4, "/trash/newspaper.svg"),
        OLD_BATTERY(5, "/trash/old_battery.svg"),
        PLASTIC_BOTTLE(6, "/trash/plastic_bottle.svg");

        final int index;
        final String path;

        TrashRenderType(int index, String path) {
            this.index = index;
            this.path = path;
        }
    }

    public TrashDrawing() {
        super(TrackFamily.values().length);
    }

    @Override
    protected Image getCurrentDrawingImage(Trash entity) {
        if (entity instanceof Apple)            return getImage(0);
        if (entity instanceof Banana)           return getImage(1);
        if (entity instanceof ChemicalWaste)    return getImage(2);
        if (entity instanceof GlassBottle)      return getImage(3);
        if (entity instanceof Newspaper)        return getImage(4);
        if (entity instanceof OldBattery)       return getImage(5);
        if (entity instanceof PlasticBottle)    return getImage(6);
        throw new IllegalArgumentException("Unknown: " + entity.getClass());
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends Trash> context) {
        for (TrashRenderType renderType : TrashRenderType.values()) {
            Image image = PaintUtils.loadFieldImage(
                Objects.requireNonNull(
                    getClass().getResourceAsStream(renderType.path),
                    "Resource not found: " + renderType.path
                ),
                0,                     // Direction - UP
                targetSize                        // scale to the actual size of a field
            );
            setImage(renderType.ordinal(), image);
        }
    }
}
