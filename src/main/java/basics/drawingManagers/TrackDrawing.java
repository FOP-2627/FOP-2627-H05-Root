package basics.drawingManagers;

import basics.entities.racing.Track;
import basics.entities.racing.TrackFamily;
import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.Objects;

public class TrackDrawing extends SvgBasedDrawing<Track> {
    /**
     * Constructs a new SvgBasedDrawing instance with the specified number of images.
     */
    public TrackDrawing() {
        super(2);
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
                0,      // Direction - UP
                targetSize          // scale to the actual size of a field
            );
            setImage(family.ordinal(), image);
        }
    }

    private String getPathForFamily(TrackFamily family) {
        return switch (family) {
            case STRAIGHT   -> "/speed.svg";
            case TURN  -> "/banana.svg";
        };
    }
}
