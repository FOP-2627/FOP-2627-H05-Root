package basics.regisseurs;


import fopbot.FieldEntity;
import fopbot.KarelWorld;
import fopbot.World;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;


public abstract class BaseRegisseur {
    protected KarelWorld world;

    protected final int DEFAULT_WORLD_WIDTH;
    protected final int DEFAULT_WORLD_HEIGHT;


    public BaseRegisseur() {
        this.world = World.getGlobalWorld();

        DEFAULT_WORLD_HEIGHT = 10;
        DEFAULT_WORLD_WIDTH = 10;

        initWorld();
    }

    public BaseRegisseur(int width, int height){
        this.world = World.getGlobalWorld();

        DEFAULT_WORLD_WIDTH = width;
        DEFAULT_WORLD_HEIGHT = height;

        initWorld();
    }

    public void start() {
        registerSprites();
        setupWorld();
        spawnRobots();

        run();
        onFinish();
    }

    protected abstract void run();

    /**
     * Sets up the world with specific entities and structures after its initialization.
     */
    @DoNotTouch
    protected abstract void setupWorld();

    @DoNotTouch
    protected abstract void spawnRobots();

    @DoNotTouch
    protected abstract boolean isFinished();

    @DoNotTouch
    protected abstract void registerSprites();

    @DoNotTouch
    protected void onFinish(){
        System.out.println("Task complete !");
    }


    /**
     * Initializes the world.
     */
    @DoNotTouch
    protected void initWorld() {
        World.setSize(DEFAULT_WORLD_WIDTH, DEFAULT_WORLD_HEIGHT);
        World.setVisible(true);
    }

    @DoNotTouch
    protected void initWorld(int width, int height) {
        World.setSize(width, height);
        World.setVisible(true);
    }
}
