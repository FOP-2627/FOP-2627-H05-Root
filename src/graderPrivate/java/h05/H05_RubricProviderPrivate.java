package h05;

import h05.worlds.sorting.container.GreenContainer;
import h05.worlds.sorting.container.HazardContainer;
import org.objectweb.asm.*;
import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;
import org.sourcegrade.jagr.api.testing.ClassTransformer;
import org.sourcegrade.jagr.api.testing.RubricConfiguration;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;

public class H05_RubricProviderPrivate implements RubricProvider {

    // H5.1
    private static final Criterion H5_1_1 = Criterion.builder()
        .shortDescription("H5.1.1 | Recyclebarer Müll")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion(
                "Die Enumeration wurde vollständig und korrekt erstellt.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testRecyclingTypeEnum")))
            )
        .build();

    private static final Criterion H5_1_2 = Criterion.builder()
        .shortDescription("H5.1.2 | Eigenschaften von Müll")
        .maxPoints(3)
        .minPoints(0)
        .addChildCriteria(
            criterion("Alle Interfaces wurden korrekt erstellt.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testTrashPropertyInterfacesExistAndInheritCorrectly"))),
            criterion("Alle abstrakte Methoden wurden korrekt deklariert.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testTrashPropertyInterfaceMethods"))),
            criterion("Die Default-Methode wurde korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testFlammableDefaultWarning")))
        )
        .build();

    private static final Criterion H5_1_3 = Criterion.builder()
        .shortDescription("H5.1.3 | Müll ist einsammelbar")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Klasse Trash implementiert Collectible. " +
                "Die Klasse Trash ist abstrakt und implementiert nicht die Methode aus dem Interface.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testTrashIsCollectibleAndAbstract")))
        )
        .build();

    private static final Criterion H5_1_4 = Criterion.builder()
        .shortDescription("H5.1.4 | Der Müll")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion("Alle Klassen implementieren die korrekten Interfaces.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testConcreteTrashClassHierarchyAndInterfaces"))),
            criterion("Alle Methoden aller implementierten Interfaces wurden korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H051TrashTypesTests.class.getDeclaredMethod("testConcreteTrashMethodResults")))
        )
        .build();

    // H5.2
    private static final Criterion H5_2_1 = Criterion.builder()
        .shortDescription("H5.2.1 | Der Greifarm")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface wurde korrekt erstellt. " +
                "Die Methode wurde korrekt deklariert.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testGrippingArmInterface")))
        )
        .build();

    private static final Criterion H5_2_2 = Criterion.builder()
        .shortDescription("H5.2.2 | Der Rucksack")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface wurde korrekt erstellt. " +
                "Alle Methoden wurden korrekt deklariert.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testBackpackInterfaceMethods")))
        )
        .build();

    private static final Criterion H5_2_3 = Criterion.builder()
        .shortDescription("H5.2.3 | Der Rucksack kann noch mehr")
        .maxPoints(5)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Konstante wurde korrekt erstellt und initialisiert.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testBackpackCapacityConstant"))),
            criterion("Zu getCurrentWeight: Der Typ wurde korrekt überprüft mit anschließendem Cast.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testGetCurrentWeightUsesTypeCheckAndCast"))),
            criterion("Die Rückgabe von getCurrentWeight() ist korrekt.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testGetCurrentWeightReturnValue"))),
            criterion("Zu getWeightCapacityFor: Der Typ wurde korrekt überprüft mit anschließendem Cast.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testHasWeightCapacityForUsesTypeCheckAndCast"))),
            criterion("Die Rückgabe von hasWeightCapacityFor() ist korrekt.",
                JUnitTestRef.ofMethod(() -> H052CoreComponentTests.class.getDeclaredMethod("testHasWeightCapacityForReturnValue")))
        )
        .build();

    // H5.3
    private static final Criterion H5_3_1 = Criterion.builder()
        .shortDescription("H5.3.1 | Rucksack vorbereiten")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Attribut wurde korrekt erstellt und initialisiert.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testBackpackAttributeAndInterfaceImplementation"))),
            criterion("Das Interface wurde mit den Methoden getItem() und removeItem() korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testBackpackInitializationGetItemsAndRemoveItem")))
        )
        .build();

    private static final Criterion H5_3_2 = Criterion.builder()
        .shortDescription("H5.3.2 | Rein damit!")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Array wird um die korrekte Anzahl erweitert.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testAddItemsExtendsArrayByCorrectAmount"))),
            criterion("Das Array bekommt alle korrekten Werte zugewiesen.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testAddItemsAssignsCorrectValuesAndRejectsTooHeavyItems")))
        )
        .build();

    private static final Criterion H5_3_3 = Criterion.builder()
        .shortDescription("H5.3.3 | Vorbereitung für den Greifarm")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion("Alle Gegenstände, die nicht Typ von Trash sind, werden gefiltert.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testCollectFiltersNonTrashItems"))),
            criterion("Es werden genau die gefährlichen Gegenstände gefiltert, deren Warnlevel größer als 1 ist.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testCollectFiltersOnlyDangerousItemsWithWarningLevelGreaterThanOne")))
        )
        .build();

    private static final Criterion H5_3_4 = Criterion.builder()
        .shortDescription("H5.3.4 | Der Greifarm")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Methode wurde korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H053CollectingRobotTests.class.getDeclaredMethod("testCollectMethodImplementation")))
        )
        .build();

    // H5.4
    private static final Criterion H5_4_1 = Criterion.builder()
        .shortDescription("H5.4.1 | Zutritt nur für passenden Müll")
        .maxPoints(3)
        .minPoints(0)
        .addChildCriteria(
            criterion("BrownContainer: Die Methode wurde korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testBrownContainerAcceptsOnlyBioTrash"))),
            criterion("GreenContainer: Die Methode wurde korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testGreenContainerAcceptsOnlyPaperTrash"))),
            criterion("HazardContainer: Die Methode wurde korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testHazardContainerAcceptsOnlyDangerousTrash")))
        )
        .build();

    private static final Criterion H5_4_2 = Criterion.builder()
        .shortDescription("H5.4.2 | Zutritt nur für passenden Müll")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion("Parameter item wurde korrekt auf Typ Trash überprüft mit anschließendem Cast.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testIsCorrectContainerChecksItemForTrashWithCast"))),
            criterion("accepts() von Container wurde korrekt aufgerufen.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testIsCorrectContainerInvokesAccepts")))
        )
        .build();

    private static final Criterion H5_4_3 = Criterion.builder()
        .shortDescription("H5.4.3 | Ein Rucksack für alles")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Methode überschreibt das Objektattribut mit dem aktualen Parameter nur, " +
                "wenn das maximale Tragegewicht nicht überschritten wird.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testSortingRobotAddItemsOverwritesOnlyWithinCapacity")))
        )
        .build();

    private static final Criterion H5_4_4 = Criterion.builder()
        .shortDescription("H5.4.4 | Rucksack packen")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Methode addItems wird korrekt mit mindestens zwei Objekten von Typ Trash aufgerufen.",
                JUnitTestRef.ofMethod(() -> H054SortingTests.class.getDeclaredMethod("testSortingRegisseurPacksBackpackWithAtLeastTwoTrashObjects")))
        )
        .build();

    // H5.5
    private static final Criterion H5_5_1 = Criterion.builder()
        .shortDescription("H5.5.1 | Kommunikation seitens des Regisseurs")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface wurde korrekt erstellt. " +
                "Die Methode wurde korrekt deklariert. " +
                "Das Interface wird samt der Methode korrekt implementiert.",
                JUnitTestRef.ofMethod(() -> H055RacingTests.class.getDeclaredMethod("testBoosterListenerInterfaceAndRegisseurImplementation")))
        )
        .build();

    private static final Criterion H5_5_2 = Criterion.builder()
        .shortDescription("H5.5.2 | Kommunikation seitens des Roboters")
        .maxPoints(3)
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Objektattribut wird korrekt erstellt und über den Konstruktor initialisiert.",
                JUnitTestRef.ofMethod(() -> H055RacingTests.class.getDeclaredMethod("testRacingRobotListenerAttributeAndConstructor"))),
            criterion("Die Methode scanItemOnCurrentField wird aufgerufen.",
                JUnitTestRef.ofMethod(() -> H055RacingTests.class.getDeclaredMethod("testRacingRobotCollectInvokesScanItemOnCurrentField"))),
            criterion("Die Methode boosterCollected wird korrekt mit this und Cast aufgerufen.",
                JUnitTestRef.ofMethod(() -> H055RacingTests.class.getDeclaredMethod("testRacingRobotCollectInvokesBoosterCollectedWithThisAndCast")))
        )
        .build();

    private static final Criterion H5_5_3 = Criterion.builder()
        .shortDescription("H5.5.3 | Ups, der Konstruktor ist anders!")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Der Konstruktoraufruf wurde korrekt angepasst.",
                JUnitTestRef.ofMethod(() -> H055RacingTests.class.getDeclaredMethod("testSpawnRobotsUsesAdjustedRacingRobotConstructor")))
        )
        .build();

    private static final Criterion H5_1 = Criterion.builder()
        .shortDescription("H5.1 | Bevor die Rennstrecke gesäubert werden kann, muss sie zugemüllt werden!")
        .addChildCriteria(H5_1_1, H5_1_2, H5_1_3, H5_1_4)
        .build();

    private static final Criterion H5_2 = Criterion.builder()
        .shortDescription("H5.2 | Dem Roboter fehlt es an Komponenten ")
        .addChildCriteria(H5_2_1, H5_2_2, H5_2_3)
        .build();

    private static final Criterion H5_3 = Criterion.builder()
        .shortDescription("H5.3 | Der Roboter wird ungeduldig")
        .addChildCriteria(H5_3_1, H5_3_2, H5_3_3, H5_3_4)
        .build();

    private static final Criterion H5_4 = Criterion.builder()
        .shortDescription("H5.4 | Der Müll muss ordnungsgerecht entsorgt werden")
        .addChildCriteria(H5_4_1, H5_4_2, H5_4_3, H5_4_4)
        .build();

    private static final Criterion H5_5 = Criterion.builder()
        .shortDescription("H5.5 |  RacingRobot")
        .addChildCriteria(H5_5_1, H5_5_2, H5_5_3)
        .build();

    public static final Rubric RUBRIC = Rubric.builder()
        .title("H05 | The Fast & The Strongly Typed: Eco Drift")
        .addChildCriteria(H5_1, H5_2, H5_3, H5_4, H5_5)
        .build();

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }
}
