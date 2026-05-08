package h05;

import basics.regisseurs.BaseRegisseur;
import basics.regisseurs.RecyclingRegisseur;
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
        BaseRegisseur actualReg = new RecyclingRegisseur();

        actualReg.start();
    }
}
