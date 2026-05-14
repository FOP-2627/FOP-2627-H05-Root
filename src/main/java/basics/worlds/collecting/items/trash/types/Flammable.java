package basics.worlds.collecting.items.trash.types;

public interface Flammable extends Dangerous {
    default String warning() {
        return "This can burst into flames easily!";
    }
}
