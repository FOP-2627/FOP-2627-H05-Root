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
public class BoosterDrawing extends FamilyBasedDrawing<Booster, BoosterFamily> {

    public BoosterDrawing(){
        super(BoosterFamily.values());
    }

    @Override
    protected BoosterFamily getFamily(Booster booster){
        return booster.getFamily();
    }

    @Override
    protected String getPath(BoosterFamily family) {
        return switch (family) {
            case SPEED   -> "/boosters/lightning.svg";
            case FREEZE  -> "/boosters/snowflake_booster.svg";
            case SHOOT  -> "/trash/banana.svg";
        };
    }
}
