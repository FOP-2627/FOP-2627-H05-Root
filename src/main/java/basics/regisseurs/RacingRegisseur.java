package basics.regisseurs;

import basics.drawingManagers.BoosterDrawing;
import basics.entities.racing.Booster;
import basics.entities.Item;
import basics.entities.MyRobot;
import basics.entities.racing.BoosterFamily;
import basics.entities.racing.RacingRobot;
import fopbot.*;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Map;

public class RacingRegisseur extends BaseRegisseur{

    // distance till wall
    private static final int MAIN_TRACK   = 0;
    private static final int FIRST_TRACK  = 1;
    private static final int SECOND_TRACK = 2;

    RacingRobot mainRobot;
    RacingRobot firstEnemy;
    RacingRobot secondEnemy;

    RacingRobot winer;

    @Override
    protected void run() {

        do{
            doStep(mainRobot, MAIN_TRACK);
            doStep(firstEnemy, FIRST_TRACK);
            doStep(secondEnemy, SECOND_TRACK);
        }
        while(!isFinished());
    }

    private void doStep(RacingRobot robot, int offset){
        robot.tickStatus();

        if (robot.isFrozen() || robot.isTurnedOff()) return;

        moveAlongTrack(robot, offset);
        checkBooster(robot, offset);
    }

    private void checkBooster(RacingRobot robot, int offset) {
        Item[] items = getAllItemsOnMyField(robot);

        for(int i = 0; i < items.length; i++){
            if(items[i] instanceof Booster){
                applyBooster(robot, (Booster) items[i], offset);
                World.getGlobalWorld().removeFieldEntity(items[i]);
                System.out.println("Booster found !");
            }
        }
    }

    private Item[] getAllItemsOnMyField(RacingRobot robot){
        return World.getGlobalWorld().getField(robot.getX(), robot.getY())
            .getEntities()
            .stream()
            .filter(e -> e instanceof Item)
            .map(e -> (Item) e)
            .toArray(Item[]::new);
    }

    private void applyBooster(RacingRobot robot, Booster booster, int offset) {
        switch (booster.getFamily()) {

            case SPEED ->  {
                doStep(robot, offset);
                doStep(robot, offset);
            }

            case FREEZE -> {
                firstEnemy.freeze(3);
                secondEnemy.freeze(3);
            }

            case SHOOT -> {
                secondEnemy.freeze(5);
            }
        }
    }

    private void moveAlongTrack(MyRobot robot, int offset){
        if(shouldTurn(robot, offset)){
            robot.faceInGivenDirection(clockwise(robot.getDirection()));
        }
        else{
            robot.move();
        }
    }

    private boolean shouldTurn(MyRobot robot, int offset){
        int x = robot.getX();
        int y = robot.getY();
        int maxX = DEFAULT_WORLD_WIDTH - 1 - offset;
        int maxY = DEFAULT_WORLD_HEIGHT - 1 - offset;

        return switch (robot.getDirection()){
            case UP -> y == maxY;
            case RIGHT -> x == maxX;
            case DOWN -> y == offset;
            case LEFT -> x == offset;
        };
    }

    private Direction clockwise(Direction dir){
        return switch (dir) {
            case UP -> Direction.RIGHT;
            case RIGHT -> Direction.DOWN;
            case DOWN -> Direction.LEFT;
            case LEFT -> Direction.UP;
        };
    }

    @Override
    protected void setupWorld() {
        World.getGlobalWorld().placeFieldEntity(new Booster(0, 2, BoosterFamily.FREEZE));
        World.getGlobalWorld().placeFieldEntity(new Booster(0, 6, BoosterFamily.SPEED));
        World.getGlobalWorld().placeFieldEntity(new Booster(5, DEFAULT_WORLD_HEIGHT-1, BoosterFamily.SHOOT));
    }

    @Override
    protected void spawnRobots() {

        int initialY = DEFAULT_WORLD_HEIGHT / 2;

        mainRobot = new RacingRobot(0, initialY, Direction.UP);
        firstEnemy = new RacingRobot(1, initialY, Direction.UP);
        secondEnemy = new RacingRobot(2, initialY, Direction.UP);
    }

    @Override
    protected boolean isFinished() {

        if(mainRobot.getX() == MAIN_TRACK && mainRobot.getY() == DEFAULT_WORLD_HEIGHT / 2){
            winer = mainRobot;
        }
        else if(firstEnemy.getX() == FIRST_TRACK && firstEnemy.getY() == DEFAULT_WORLD_HEIGHT / 2){
            winer = firstEnemy;
        }
        else if(secondEnemy.getX() == SECOND_TRACK && secondEnemy.getY() == DEFAULT_WORLD_HEIGHT / 2){
            winer = secondEnemy;
        }

        return winer != null;
    }

    @Override
    protected void registerSprites() {
        world.setDrawingRegistry(
            DrawingRegistry.builder(DrawingRegistry.DEFAULT)
                .addAll(
                    Map.ofEntries(
                        Map.entry(Wall.class, new WallDrawing()),
                        Map.entry(Robot.class, new RobotDrawing()),
                        Map.entry(Booster.class, new BoosterDrawing())
                    )
                ).build(Comparator.comparingInt(this::getDrawingPriority)
                ));
    }

    private int getDrawingPriority(@NotNull FieldEntity entity) {
        return switch (entity) {
            case Wall w -> 0;
            case Booster b -> 1;
            case Robot r -> 2;
            default -> -1;
        };
    }

    @Override
    protected void onFinish() {
        System.out.println("The race is over !");
        if(winer == null) return;

        if(winer.equals(mainRobot)){
            System.out.println("You won !!!");
        }
        else{
            System.out.println("Oh no, you lost :(");
        }
    }
}
