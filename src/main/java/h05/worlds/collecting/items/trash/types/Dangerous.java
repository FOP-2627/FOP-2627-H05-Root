package h05.worlds.collecting.items.trash.types;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired
public interface Dangerous {
    int getWarningLevel();
    String warning();
}
