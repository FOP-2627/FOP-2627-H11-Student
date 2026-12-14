package h11;

import h11.pub.DetachFruitTest;
import h11.pub.ShrinkFruitTest;
import h11.pub.SnakeGrowthTest;
import h11.pub.SnakeMovementTest;
import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;

import java.util.List;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;
import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.graderPrivateOnly;

public class H11_RubricProviderPublic implements RubricProvider {

    // H1
    private static final Criterion H11_1_1 = Criterion.builder()
        .shortDescription("H11.1.1 | Element iterativ hinzufügen")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Methode fügt das übergebene Objekt an das Ende der Liste ein, wenn die Liste nicht leer ist.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeGrowthTest.class.getDeclaredMethod(
                    "addIterTest", List.class, Object.class, List.class))
            ),
            criterion("Die Methode fügt das übergebene Objekt der Liste hinzu, wenn die Liste leer ist.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeGrowthTest.class.getDeclaredMethod("addToEmptyListIterTest"))
            ),
            criterion("Die Methode wurde Iterativ implementiert.",
                -2,
                JUnitTestRef.ofMethod(() -> SnakeGrowthTest.class.getDeclaredMethod("testIterativeVA0"))))
        .build();

    private static final Criterion H11_1_2 = Criterion.builder()
        .shortDescription("H11.1.2 | Element rekursiv hinzufügen")
        .maxPoints(3)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Bei einer leeren Liste wird das übergebene Objekt als head eingefügt.", 1),
            privateGraderOnly("Das neue Objekt wird der Liste zugefügt (es darf falsch angehängt werden)", 1),
            privateGraderOnly("Das neue Objekt wird korrekt an das Ende der Liste angehängt.", 1),
            privateGraderOnly("Die Methode wurde Rekursiv implementiert.", -3))
        .build();

    private static final Criterion H11_1_3 = Criterion.builder()
        .shortDescription("H11.1.3 | Schlange wachsen lassen")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Liste wird um ein neues Body-Segment erweitert.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeGrowthTest.class.getDeclaredMethod("extensionTest"))))
        .build();

    // H2
    private static final Criterion H11_2_1 = Criterion.builder()
        .shortDescription("H11.2.1 | Iterator implementieren")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            criterion(("Die Methode hasNext() gibt genau dann true zurück, wenn mindestens ein weiteres Listenelement vorhanden ist."),
                1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("iteratorHasNextTest",
                        List.class)),
                    JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("iteratorAnonymousClassTest"))
                )),
            criterion(("Die Methode next() gibt den key-Wert des aktuellen Listenelements zurück und setzt den Iterator auf das nächste Element. Andernfalls wird eine NoSuchElementException geworfen."),
                1,
                JUnitTestRef.and(JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("iteratorNextCorrectOrderTest",
                        List.class)),
                    JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("iteratorNextExceptionTest",
                        List.class)),
                    JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("iteratorAnonymousClassTest"))
                ))
        )
        .build();

    private static final Criterion H11_2_2 = Criterion.builder()
        .shortDescription("H11.2.2 | Letztes Element bestimmen")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Die Methode wirft bei einer leeren Liste eine NoSuchElementException.", 1),
            privateGraderOnly("Die Methode gibt bei einer nichtleeren Liste korrekt das letzte Element zurück, unabhängig davon, ob die Liste ein oder mehrere Elemente enthält.", 1),
            privateGraderOnly("Die Verbindlichen Anforderungen wurden eingehalten", -2))
        .build();

    private static final Criterion H11_2_3 = Criterion.builder()
        .shortDescription("H11.2.3 | Element am Index bestimmen")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Die Methode wirft bei einem ungültigen Index (< 0 oder >= size) eine IndexOutOfBoundsException.", 1),
            privateGraderOnly("Die Methode gibt bei einem gültigen Index das korrekte Listenelement zurück.", 1),
            privateGraderOnly("Die Verbindliche Anforderung wurde eingehalten.", -2
            ))
        .build();

    private static final Criterion H11_2_4 = Criterion.builder()
        .shortDescription("H11.2.4 | Letztes Element verschieben")
        .maxPoints(5)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Methode wirft bei einem ungültigen Index (< 0 oder >= size) eine IndexOutOfBoundsException.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("moveOutOfBoundsTest",
                    List.class,
                    int.class))
            ),
            criterion("Bei einer 1-elementigen Liste sowie beim Zielindex des letzten Elements bleibt die Liste unverändert.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("moveLastToIndexUnchangedTest",
                    List.class,
                    int.class))
            ),
            criterion("Das letzte Element wird bei einer Liste mit mindestens 2 Elementen korrekt entfernt, ohne die übrige Reihenfolge oder die Verkettung zu beschädigen.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("moveLastToIndexRemovesLastTest",
                    List.class,
                    int.class,
                    List.class))
            ),
            criterion("Das entfernte letzte Element wird bei Zielindex 0 korrekt als neues Kopfelement eingefügt.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("moveLastToIndexZeroTest",
                    List.class,
                    List.class))
            ),
            criterion("Das entfernte letzte Element wird bei einem gültigen Zielindex größer als 0 korrekt an dieser Position eingefügt; die Reihenfolge der übrigen Elemente bleibt erhalten.",
                1,
                JUnitTestRef.ofMethod(() -> SnakeMovementTest.class.getDeclaredMethod("moveLastToIndexTest",
                    List.class,
                    int.class,
                    List.class))
            ))
        .build();

    private static final Criterion H11_2_5 = Criterion.builder()
        .shortDescription("H11.2.5 | Schlangenkörper bewegen")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Die Methode behandelt alle 3 Fälle korrekt: " +
                    "Bei einer Listenlänge von 1 wird nichts ausgeführt; " +
                    "bei einer Listenlänge von 2 wird moveSegmentToHeadAsTail(...) mit dem letzten Listenelement aufgerufen; " +
                    "bei einer Listenlänge größer als 2 werden die Form des vorletzten Elements zu TAIL aktualisiert, " +
                    "moveSegmentToHeadAsTrunk(...) mit dem letzten Listenelement aufgerufen " +
                    "und moveLastToIndex(1) ausgeführt.",
                1))
        .build();

    // H3
    private static final Criterion H11_3_1 = Criterion.builder()
        .shortDescription("H11.3.1 | Element rekursiv entfernen")
        .maxPoints(5)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Bei einem ungültigen Index (< 0 oder >= size) wird eine IndexOutOfBoundsException geworfen.", 1),
            privateGraderOnly("Beim Entfernen an Index 0 wird head auf das nachfolgende ListItem gesetzt.", 1),
            privateGraderOnly("Beim Entfernen eines Elements an einem Index größer als 0 wird die Verkettung korrekt angepasst.", 1),
            privateGraderOnly("Die Methode gibt den Schlüssel des entfernten Elements zurück.", 1),
            privateGraderOnly("Nach dem erfolgreichen Entfernen wird size genau um 1 verringert.", 1),
            privateGraderOnly("Die Methode wurde Rekursiv implementiert.", -5)
        )
        .build();

    private static final Criterion H11_3_2 = Criterion.builder()
        .shortDescription("H11.3.2 | Schlange kürzen")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            criterion("Im Fall SHRINK wird ein Element mit segments.removeAt(...) aus der Liste entfernt und das zurückgegebene SnakeSegment anschließend an removeFieldEntity(...) übergeben.",
                1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> ShrinkFruitTest.class.getDeclaredMethod("applyFoodEffectShrinkTest")),
                    JUnitTestRef.ofMethod(() -> ShrinkFruitTest.class.getDeclaredMethod("applyFoodEffectShrinkGameOverTest"))
                )
            ))
        .build();

    // H4
    private static final Criterion H11_4_1 = Criterion.builder()
        .shortDescription("H11.4.1 | Passende Elemente entfernen")
        .maxPoints(5)
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Methode prüft jedes Listenelement mit pred.test(...).",
                1,
                JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("deletePredMatchesTestsEveryElement",
                    List.class
                ))
            ),
            criterion("Ein einzelnes übereinstimmendes Element am Listenanfang wird korrekt behandelt (head wird korrekt aktualisiert).",
                1,
                JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("deletePredMatchesHeadTest"))),
            criterion("Ein einzelnes übereinstimmendes Element innerhalb der Liste wird korrekt behandelt (die Verkettung wird korrekt aktualisiert).",
                1,
                JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("deletePredMatchesMiddleTest"))),
            criterion("Mehrere direkt aufeinanderfolgende übereinstimmende Elemente werden korrekt behandelt.",
                1,
                JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("deletePredMatchesConsecutiveTest"))),
            criterion("Für jedes entfernte Element wird size um 1 verringert. Eine neue Liste mit den Schlüsselwerten aller übereinstimmenden Elemente wird zurückgegeben.",
                1,
                JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("deletePredMatchesSizeAndReturnTest"))),
            criterion("Die Methode wurde Iterative implementiert",
                -5,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("deletePredMatchesDoesNotUseRemoveAtTest")),
                    JUnitTestRef.ofMethod(() -> DetachFruitTest.class.getDeclaredMethod("testIterativeVA6"))
                ))
        )
        .build();

    private static final Criterion H11_4_2 = Criterion.builder()
        .shortDescription("H11.4.2 | Abwerffähigkeit von Körpersegmenten aktivieren")
        .maxPoints(1)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Bei ENABLE_DETACH wird bei jedem BodySegment setDetachAbility(true) aufgerufen; das HeadSegment bleibt unverändert.", 1))
        .build();

    private static final Criterion H11_4_3 = Criterion.builder()
        .shortDescription("H11.4.3 | Körpersegmente abwerfen")
        .maxPoints(2)
        .minPoints(0)
        .addChildCriteria(
            privateGraderOnly("Alle (und nur) BodySegment-Objekte mit aktivierter detachAbility werden mithilfe von deletePredMatches(...) entfernt.", 1),
            privateGraderOnly("Die von deletePredMatches(...) zurückgegebene Liste wird an removeFieldEntities(...) übergeben.", 1))
        .build();

    private static final Criterion H11_1 = Criterion.builder()
        .shortDescription("H11_1 | Das Wachstum der Schlange")
        .addChildCriteria(H11_1_1, H11_1_2, H11_1_3)
        .build();

    private static final Criterion H11_2 = Criterion.builder()
        .shortDescription("H11_2 | Die Bewegung der Schlange")
        .addChildCriteria(H11_2_1, H11_2_2, H11_2_3, H11_2_4, H11_2_5)
        .build();

    private static final Criterion H11_3 = Criterion.builder()
        .shortDescription("H11_3 | ShrinkFruit")
        .addChildCriteria(H11_3_1, H11_3_2)
        .build();

    private static final Criterion H11_4 = Criterion.builder()
        .shortDescription("H11_4 | DetachFruit")
        .addChildCriteria(H11_4_1, H11_4_2, H11_4_3)
        .build();

    private static final Rubric RUBRIC = Rubric.builder()
        .title("Snake")
        .addChildCriteria(H11_1, H11_2, H11_3, H11_4)
        .build();

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }

    private static Criterion privateGraderOnly(String description, int points) {
        return Criterion.builder()
            .shortDescription(description)
            .minPoints(Math.min(points, 0))
            .maxPoints(Math.max(points, 0))
            .grader(graderPrivateOnly(points))
            .build();
    }
}
