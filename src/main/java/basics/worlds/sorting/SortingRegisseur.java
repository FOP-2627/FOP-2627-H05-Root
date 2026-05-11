package basics.worlds.sorting;

import basics.drawingManagers.ContainerDrawing;

import basics.core.Item;
import basics.entities.recycling.*;
import basics.entities.trash.*;
import basics.core.BaseRegisseur;
import fopbot.*;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Map;

public class SortingRegisseur extends BaseRegisseur {
    public SortingRobot robot;

    private TrashStorage[] containers;

    @Override
    protected void run() {
        for (TrashStorage container : containers) {
            robot.goToContainer(container);
            robot.sortInto();
        }
    }

    @Override
    protected void spawnRobots() {
        robot = new SortingRobot(0,0, Direction.RIGHT);

        robot.loadBackpack(new Item[]{
            new Newspaper(0, 0),
            new Apple(0, 0),
            new GlassBottle(0, 0),
            new OldBattery(0, 0),
            new PlasticBottle(0, 0),
            new ChemicalWaste(0, 0),
            new Banana(0, 0),
            new Newspaper(0, 0)
        });
    }

    @Override
    protected boolean isFinished() {
        return robot.isBackpackEmpty();
    }

    @Override
    protected void onFinish() {
        System.out.println("Sorting process is over !");
    }


    // <editor-fold defaultstate="collapsed" desc="========== [ SYSTEM INTERNAL: DO NOT MODIFY BEYOND THIS POINT ] ==========">

    // ............................................................................
    // .                                                                          .
    // .    /\_/\  USER-LAND ENDS HERE                                            .
    // .   ( o.o ) Below lies the Abyss of Implementation Details.                .
    // .    > ^ <  No changes needed beyond this point.                           .
    // .                                                                          .
    // .                           ≽^•⩊•^≼                                        .
    // ............................................................................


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
    protected void setupWorld() {
        containers = new TrashStorage[5];
        containers[0] = new BlueContainer(2, 2);
        containers[1] = new BrownContainer(3, 2);
        containers[2] = new GreenContainer(4, 2);
        containers[3] = new TrashCan(5, 2, 10);
        containers[4] = new BioHazardContainer(7, 2);

        World.getGlobalWorld().placeFieldEntity(containers[0]);
        World.getGlobalWorld().placeFieldEntity(containers[1]);
        World.getGlobalWorld().placeFieldEntity(containers[2]);
        World.getGlobalWorld().placeFieldEntity(containers[3]);
        World.getGlobalWorld().placeFieldEntity(containers[4]);
    }

    @Override
    protected void initWorld() {
        World.setSize(10, 4);
        World.setVisible(true);
    }

    // </editor-fold>
}
