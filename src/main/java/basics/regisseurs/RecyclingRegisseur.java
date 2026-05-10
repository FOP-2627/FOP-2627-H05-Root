package basics.regisseurs;

import fopbot.*;
import basics.entities.GarbageCollector;
import basics.entities.Item;
import basics.drawingManagers.ItemDrawing;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.util.Comparator;
import java.util.Map;

public class RecyclingRegisseur extends BaseRegisseur{

    public GarbageCollector robot;

    @Override
    protected void setupWorld() {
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
        robot = new GarbageCollector(0,0, Direction.RIGHT);
    }

    protected void run(){
        robot.faceInGivenDirection(Direction.RIGHT);

        for (int i = 0; i < DEFAULT_WORLD_HEIGHT; i++) {
            for (int j = 0; j < DEFAULT_WORLD_WIDTH; j++) {
                if (robot.isOnItem()) {
                    robot.collect();
                }

                if (j < DEFAULT_WORLD_WIDTH - 1) {
                    robot.move();
                }
            }

            if (i < DEFAULT_WORLD_HEIGHT - 1) {
                robot.faceInGivenDirection(Direction.UP);
                robot.move();

                if (i % 2 == 0) {
                    robot.faceInGivenDirection(Direction.LEFT);
                } else {
                    robot.faceInGivenDirection(Direction.RIGHT);
                }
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
