package basics.entities;
import fopbot.FieldEntity;
public class Booster extends FieldEntity {
    private final BoosterFamily family;

    public Booster(int x, int y, BoosterFamily family){
        super(x, y);
        this.family = family;
    }
    public BoosterFamily getFamily() {
        return family;
    }
}
