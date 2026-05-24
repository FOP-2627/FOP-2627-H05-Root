package h05.worlds.collecting.items.trash.types;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public interface Flammable extends Dangerous {
    default String warning() {
        return "This can burst into flames easily!";
    }
}
