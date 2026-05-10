package basics.regisseurs;

import basics.drawingManagers.ContainerDrawing;

import basics.entities.SortingRobot;
import basics.entities.recycling.*;
import fopbot.*;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Map;

public class SortingRegisseur extends BaseRegisseur{
    public SortingRobot robot;

    @Override
    protected void run() {
        while(!isFinished()){
            System.out.println("do stuff");
        }
    }

    @Override
    protected void setupWorld() {
        World.getGlobalWorld().placeFieldEntity(new BlueContainer(0, 3));
        World.getGlobalWorld().placeFieldEntity(new BrownContainer(1, 3));
        World.getGlobalWorld().placeFieldEntity(new GreenContainer(2, 3));
        World.getGlobalWorld().placeFieldEntity(new TrashCan(3, 3, 10));
        World.getGlobalWorld().placeFieldEntity(new BioHazardContainer(4, 3));
    }

    @Override
    protected void spawnRobots() {
        robot = new SortingRobot(0,0, Direction.RIGHT, 0);
    }

    @Override
    protected boolean isFinished() {
        return robot.getCapacity() == 0;
    }

    @Override
    protected void registerSprites() {
        world.setDrawingRegistry(
            DrawingRegistry.builder(DrawingRegistry.DEFAULT)
                .addAll(
                    Map.ofEntries(
                        Map.entry(Robot.class, new RobotDrawing()),
                        Map.entry(TrashStorage.class, new ContainerDrawing())
                    )
                ).build(Comparator.comparingInt(this::getDrawingPriority)
                ));
    }

    private int getDrawingPriority(@NotNull FieldEntity entity) {
        return switch (entity) {
            case TrashStorage i -> 0;
            case Robot r -> 2;
            default -> -1;
        };
    }

    @Override
    protected void onFinish() {
        System.out.println("Sorting process is over !");
    }
}
