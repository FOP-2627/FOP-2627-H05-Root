package basics.drawingManagers;

import basics.entities.racing.Booster;
import basics.entities.racing.BoosterFamily;

import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;

import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;
import java.util.Objects;

@DoNotTouch
public class BoosterDrawing extends SvgBasedDrawing<Booster> {

    public BoosterDrawing(){
        super(BoosterFamily.values().length);
    }

    @Override
    protected Image getCurrentDrawingImage(Booster entity) {
        return getImage(entity.getFamily().ordinal());
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends Booster> context) {
        for (BoosterFamily family : BoosterFamily.values()) {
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

    private String getPathForFamily(BoosterFamily family) {
        return switch (family) {
            case SPEED   -> "/boosters/lightning.svg";
            case FREEZE  -> "/boosters/snowflake_booster.svg";
            case SHOOT  -> "/boosters/banana.svg";
        };
    }
}
