package basics.drawingManagers;

import fopbot.DrawingContext;
import fopbot.PaintUtils;
import fopbot.SvgBasedDrawing;

import basics.entities.Item;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;
import java.util.Objects;

@DoNotTouch
public class ItemDrawing extends SvgBasedDrawing<Item> {

    public ItemDrawing(){
        super(1);
    }

    @Override
    protected Image getCurrentDrawingImage(Item entity) {
        return getImage(0);
    }

    @Override
    protected void loadImages(int targetSize, @NotNull DrawingContext<? extends Item> context) {
        String path = "/boosters/speed.svg";
        Image image = PaintUtils.loadFieldImage(
            Objects.requireNonNull(
                getClass().getResourceAsStream(path),
                "Resource not found: " + path
            ),
            0,      // Direction - UP
            targetSize          // scale to the actual size of a field
        );
        setImage(0, image);
    }
}
