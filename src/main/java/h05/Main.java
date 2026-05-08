package h05;

import basics.entities.Booster;
import basics.entities.BoosterDrawing;
import basics.regisseurs.BaseRegisseur;
import basics.regisseurs.RecyclingRegisseur;
import fopbot.*;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Map;

/**
 * Main entry point in executing the program.
 */
public class Main {

    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        BaseRegisseur actualReg = new RecyclingRegisseur();

        actualReg.start();
    }
}
