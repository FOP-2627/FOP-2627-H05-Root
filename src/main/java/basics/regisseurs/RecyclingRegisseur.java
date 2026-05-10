package basics.regisseurs;

import basics.entities.recycling.BlueContainer;
import basics.entities.recycling.GreenContainer;
import basics.entities.trash.*;
import fopbot.*;
import basics.entities.RobotCollector;
import basics.entities.Item;
import basics.drawingManagers.ItemDrawing;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.BiFunction;

public class RecyclingRegisseur extends BaseRegisseur{

    public RobotCollector robot;

    @Override
    protected void setupWorld() {

        int width = World.getWidth();
        int height = World.getHeight();
        int totalTiles = width * height;

        // collect all the tiles and shuffle they randomly
        List<int[]> positions = new ArrayList<>(totalTiles);
        for(int y = 0; y < width; y++){
            for(int x = 0; x < height; x++){
                positions.add(new int[]{x, y});
            }
        }

        Collections.shuffle(positions);

        List<BiFunction<Integer, Integer, Item>> factories = List.of(
            Apple::new,
            Banana::new,
            GlassBottle::new,
            Newspaper::new,
            PlasticBottle::new,
            Snake::new,
            BlueContainer::new,
            GreenContainer::new,
            ChemicalWaste::new,
            OldBattery::new
        );


        // pick only 1/3 of the positions on the field and spawn item
        for(int i = 0; i < totalTiles / 3; i++){
            int[] ranPos = positions.get(i);

            BiFunction<Integer, Integer, Item> factory = factories.get(i % factories.size());

            World.getGlobalWorld().placeFieldEntity(
                factory.apply(ranPos[0], ranPos[1])
            );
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
        robot = new RobotCollector(0,0, Direction.RIGHT);
    }

    protected void run(){
        robot.faceInGivenDirection(Direction.RIGHT);

        for (int i = 0; i < DEFAULT_WORLD_HEIGHT; i++) {
            for (int j = 0; j < DEFAULT_WORLD_WIDTH; j++) {
                if (robot.isOnItem()) {
                    robot.collectIfSave();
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
