package basics.drawingManagers;

import basics.entities.racing.Track;
import basics.entities.racing.TrackFamily;
import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;
import java.util.Objects;

@DoNotTouch
public class TrackDrawing extends SvgBasedDrawing<Track> {

    /**
     * Constructs a new SvgBasedDrawing instance with the specified number of images.
     */
    public TrackDrawing() {
        super(TrackFamily.values().length);
    }

    @Override
    protected Image getCurrentDrawingImage(Track entity) {
        return getImage(entity.getFamily().ordinal());
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends Track> context) {
        for (TrackFamily family : TrackFamily.values()) {
            String path = getPathForFamily(family);
            Image image = PaintUtils.loadFieldImage(
                Objects.requireNonNull(
                    getClass().getResourceAsStream(path),
                    "Resource not found: " + path
                ),
                family.getRotationDegrees(),      // Direction is decided in enum
                targetSize                        // scale to the actual size of a field
            );
            setImage(family.ordinal(), image);
        }
    }

    private String getPathForFamily(TrackFamily family) {
        return switch (family) {
            case STRAIGHT_H, STRAIGHT_V   -> "/track/straight_road_optimized.svg";
            case TURN_SE, TURN_WS, TURN_NW, TURN_EN  -> "/track/turn_road_optimized.svg";
            case FINISH -> "/track/finish_line.svg";
        };
    }
}
