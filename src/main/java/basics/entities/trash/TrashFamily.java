package basics.entities.trash;

public enum TrashFamily {
    APPLE(0, "/trash/apple.svg"),
    BANANA(1, "/trash/banana.svg"),
    CHEMICAL_WASTE(2, "/trash/chemical_waste.svg"),
    GLASS_BOTTLE(3, "/trash/glass_bottle.svg"),
    NEWSPAPER(4, "/trash/newspaper.svg"),
    OLD_BATTERY(5, "/trash/old_battery.svg"),
    PLASTIC_BOTTLE(6, "/trash/plastic_bottle.svg");

    final int index;
    final String path;

    TrashFamily(int index, String path) {
        this.index = index;
        this.path = path;
    }
}
