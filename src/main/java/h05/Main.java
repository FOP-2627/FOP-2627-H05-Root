package h05;

import basics.regisseurs.BaseRegisseur;
import basics.regisseurs.RacingRegisseur;
import basics.regisseurs.RecyclingRegisseur;
import basics.regisseurs.SortingRegisseur;
import fopbot.*;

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

        /*
         * To launch a specific world, use the corresponding world-class as the dynamic type of the actualReg variable.
         *
         * List of all worlds:
         * - RecyclingRegisseur: cleaning the stadium before the race
         * - SortingRegisseur:   sorting the collected garbage for recycling
         * - RacingRegisseur:    race with boosters
         *
         * Below you can see an example of how to start a world.
         * Complete the assignment fully for it to display correctly.
         */

        BaseRegisseur actualReg = new RecyclingRegisseur();
        //BaseRegisseur actualReg = new RacingRegisseur();

        actualReg.start();
    }
}
