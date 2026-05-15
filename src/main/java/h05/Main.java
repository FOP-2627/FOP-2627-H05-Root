package h05;

import basics.core.BaseRegisseur;
import basics.worlds.collecting.CollectingRegisseur;
import basics.worlds.racing.RacingRegisseur;
import basics.worlds.sorting.SortingRegisseur;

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

        BaseRegisseur actualReg = new CollectingRegisseur();
        //BaseRegisseur actualReg = new RacingRegisseur();

        actualReg.start();
    }
}
