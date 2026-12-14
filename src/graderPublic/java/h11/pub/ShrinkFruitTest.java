package h11.pub;

import fopbot.World;
import h11.Snake;
import h11.food.FoodEffect;
import h11.food.FoodService;
import h11.list.MyLinkedList;
import h11.snakeParts.BodySegment;
import h11.snakeParts.HeadSegment;
import h11.snakeParts.Shape;
import h11.snakeParts.SnakeSegment;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

import static h11.Helper.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class ShrinkFruitTest {

    // H11.3.2
    @Tag("H11.3.2")
    @Test
    public void applyFoodEffectShrinkTest() {
        try {
            FoodService foodService = new FoodService();

            HeadSegment head =
                new HeadSegment(
                    World.getWidth() / 2,
                    World.getHeight() / 2
                );

            BodySegment firstBody =
                new BodySegment(
                    World.getWidth() / 2,
                    World.getHeight() / 2 + 1,
                    Shape.TAIL_DOWN
                );

            BodySegment secondBody =
                new BodySegment(
                    World.getWidth() / 2,
                    World.getHeight() / 2 + 2,
                    Shape.TAIL_DOWN
                );

            MyLinkedList<SnakeSegment> testSegments =
                listWriter(
                    List.of(
                        head,
                        firstBody,
                        secondBody
                    )
                );

            Snake snake =
                new Snake(
                    head,
                    foodService
                );

            Field segmentsField = Snake.class.getDeclaredField("segments");
            segmentsField.setAccessible(true);

            segmentsField.set(
                snake,
                testSegments
            );

            int oldSize = testSegments.getSize();

            Method applyFoodEffect =
                Snake.class.getDeclaredMethod(
                    "applyFoodEffect",
                    FoodEffect.class
                );

            applyFoodEffect.setAccessible(true);

            applyFoodEffect.invoke(
                snake,
                FoodEffect.SHRINK
            );

            assertEquals(
                oldSize - 1,
                testSegments.getSize(),
                emptyContext(),
                r -> "SHRINK should remove exactly one segment."
            );

            List<SnakeSegment> remaining = getListElements(testSegments);

            assertEquals(
                List.of(head, secondBody),
                remaining,
                emptyContext(),
                r -> "SHRINK should remove the segment at index 1."
            );

        } catch (Exception e) {
            fail(emptyContext(), r -> "An unexpected exception was thrown: " + e);
        }
    }

    @Tag("H11.3.2")
    @Test
    public void applyFoodEffectShrinkGameOverTest() throws ReflectiveOperationException {
        FoodService foodService = new FoodService();
        HeadSegment head = new HeadSegment(
            World.getWidth() / 2,
            World.getHeight() / 2
        );

        MyLinkedList<SnakeSegment> singleSegmentList = listWriter(List.of(head));
        Snake snake = new Snake(head, foodService);

        Field segmentsField = Snake.class.getDeclaredField("segments");
        segmentsField.setAccessible(true);
        segmentsField.set(snake, singleSegmentList);

        Method applyFoodEffect = Snake.class.getDeclaredMethod("applyFoodEffect", FoodEffect.class);
        applyFoodEffect.setAccessible(true);

        InvocationTargetException thrown = assertThrows(
            InvocationTargetException.class,
            () -> applyFoodEffect.invoke(snake, FoodEffect.SHRINK),
            emptyContext(),
            r -> "SHRINK on a snake with only 1 segment should abort the game by throwing an exception."
        );

        assertTrue(
            thrown.getCause() instanceof IndexOutOfBoundsException,
            emptyContext(),
            r -> "SHRINK on a snake with only 1 segment should throw IndexOutOfBoundsException, but threw: "
                + thrown.getCause()
        );

        assertEquals(
            1,
            getInternalSize(singleSegmentList),
            emptyContext(),
            r -> "The head segment must not be removed when SHRINK fails on a 1-segment snake."
        );
        assertSameElements(
            List.of(head),
            getListElements(singleSegmentList),
            emptyContext(),
            "The snake's head must remain intact when SHRINK fails on a 1-segment snake."
        );
    }

    // Helpers
    private static int getInternalSize(MyLinkedList<?> list) throws ReflectiveOperationException {
        Field sizeField = MyLinkedList.class.getDeclaredField("size");
        sizeField.setAccessible(true);
        return sizeField.getInt(list);
    }

    private static <T> void assertSameElements(
        List<? extends T> expected, List<? extends T> actual, Context context, String message) {
        assertEquals(expected.size(), actual.size(), context, r -> message);
        for (int i = 0; i < expected.size(); i++) {
            assertSame(expected.get(i), actual.get(i), context, r -> message);
        }
    }
}
