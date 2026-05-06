package h05;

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
        generateWorld();
        GarbageCollector test = new GarbageCollector(0,0, Direction.RIGHT, 1);

        // TODO
        for(int i = 0; i < World.getHeight() - 1; i++) {
            while (test.isFrontClear()) {
                if(test.isOnItem())
                    test.collect();
                test.move();
            }

            if(test.isOnItem())
                test.collect();

            if (test.getX() > 5) {
                test.turnLeft();
                test.move();
                test.turnLeft();
            } else {
                test.turnLeft();
                test.turnLeft();
                test.turnLeft();
                test.move();
                test.turnLeft();
                test.turnLeft();
                test.turnLeft();
            }
        }


    }

    public static void generateWorld(){
        World.setSize(10, 10);
        World.setVisible(true);

        // platziert Müll
        Item[] items = new Item[6];
        for(int i = 0; i < items.length; i++){
            int x = (int)(Math.random() * World.getWidth());
            int y = (int)(Math.random() * World.getHeight());

            items[i] = new Item(x, y);

            World.getGlobalWorld().placeFieldEntity(items[i]);
        }
    }
}
