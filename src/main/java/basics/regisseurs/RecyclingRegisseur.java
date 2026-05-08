package basics.regisseurs;

import fopbot.*;
import h05.GarbageCollector;
import h05.Item;
import h05.ItemDrawing;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Map;

public class RecyclingRegisseur extends BaseRegisseur{

    public GarbageCollector robot;

    @Override
    protected void setupWorld() {
        // platziert Müll
        Item[] items = new Item[6];
        for(int i = 0; i < items.length; i++){
            int x = (int)(Math.random() * World.getWidth());
            int y = (int)(Math.random() * World.getHeight());

            items[i] = new Item(x, y);

            World.getGlobalWorld().placeFieldEntity(items[i]);
        }
    }


    protected void registerSprites(){
        world.setDrawingRegistry(
            DrawingRegistry.builder(DrawingRegistry.DEFAULT)
                .addAll(
                    Map.ofEntries(
                        Map.entry(Wall.class, new WallDrawing()),
                        Map.entry(Robot.class, new RobotDrawing()),
                        Map.entry(Item.class, new ItemDrawing())
                    )
                ).build(Comparator.comparingInt(this::getDrawingPriority)
        ));
    }


    private int getDrawingPriority(@NotNull FieldEntity entity) {
        return switch (entity) {
            case Wall w -> 0;
            case Item i -> 1;
            case Robot r -> 2;
            default -> -1;
        };
    }

    @Override
    protected void spawnRobots() {
        robot = new GarbageCollector(0,0, Direction.RIGHT, 1);
    }

    protected void run(){
        for(int i = 0; i < World.getHeight() - 1; i++) {
            while (robot.isFrontClear()) {
                if(robot.isOnItem())
                    robot.collect();
                robot.move();
            }

            if(robot.isOnItem())
                robot.collect();

            if (robot.getX() > 5) {
                robot.turnLeft();
                robot.move();
                robot.turnLeft();
            } else {
                robot.turnLeft();
                robot.turnLeft();
                robot.turnLeft();
                robot.move();
                robot.turnLeft();
                robot.turnLeft();
                robot.turnLeft();
            }
        }
    }

    @Override
    protected boolean isFinished() {
        return world.getAllFieldEntities().stream().noneMatch(e -> e instanceof Item);
    }

    @Override
    protected void onFinish() {
        System.out.println("Great! All the trash has been picked up!");
    }
}
