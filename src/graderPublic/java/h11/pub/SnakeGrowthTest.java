package h11.pub;

import fopbot.World;
import h11.Snake;
import h11.food.FoodEffect;
import h11.food.FoodService;
import h11.list.ListItem;
import h11.list.MyLinkedList;
import h11.snakeParts.BodySegment;
import h11.snakeParts.HeadSegment;
import h11.snakeParts.SnakeSegment;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

import static h11.Helper.getMethod;
import static h11.Helper.testNoRecursionInCallTree;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class SnakeGrowthTest {

    // H11.1.1
    @Tag("H11.1.1")
    @ParameterizedTest
    @MethodSource("provideTestAdd")
    public void addIterTest(List<Object> invoked, Object expectedElement, List<Object> expectedList) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .add("expectedAddedElement", expectedElement)
            .add("expectedList", expectedList)
            .build();

        MyLinkedList<Object> test = createList(invoked);
        test.addIterative(expectedElement);

        assertListMatchesReferences(test, expectedList, context);
    }

    @Tag("H11.1.1")
    @Test
    public void addToEmptyListIterTest() throws ReflectiveOperationException {
        Object expectedElement = new Object();
        Context context = contextBuilder()
            .add("expectedAddedElement", expectedElement)
            .add("expectedList", List.of(expectedElement))
            .build();

        MyLinkedList<Object> list = new MyLinkedList<>();
        list.addIterative(expectedElement);

        assertSingleElementList(list, expectedElement, context);
    }

    @Tag("H11.1.1")
    @Test
    public void testIterativeVA0() {
        testNoRecursionInCallTree(getMethod("addIterative"), new HashSet<>());
    }

    // H11.1.3
    @Tag("H11.1.3")
    @Test
    public void extensionTest() throws ReflectiveOperationException {
        FoodService foodService = new FoodService();
        Snake snake = new Snake(new HeadSegment(World.getWidth() / 2, World.getHeight() / 2), foodService);

        Field segmentsField = Snake.class.getDeclaredField("segments");
        segmentsField.setAccessible(true);

        Field sizeField = MyLinkedList.class.getDeclaredField("size");
        sizeField.setAccessible(true);

        @SuppressWarnings("unchecked")
        MyLinkedList<SnakeSegment> segments = (MyLinkedList<SnakeSegment>) segmentsField.get(snake);
        int oldSize = sizeField.getInt(segments);

        Method applyFoodEffect = Snake.class.getDeclaredMethod("applyFoodEffect", FoodEffect.class);
        applyFoodEffect.setAccessible(true);
        applyFoodEffect.invoke(snake, FoodEffect.GROW);

        assertEquals(oldSize + 1, sizeField.getInt(segments), emptyContext(),
            r -> "GROW should add exactly one new body segment.");

        Field headField = MyLinkedList.class.getDeclaredField("head");
        headField.setAccessible(true);

        Field nextField = ListItem.class.getDeclaredField("next");
        nextField.setAccessible(true);

        Field keyField = ListItem.class.getDeclaredField("key");
        keyField.setAccessible(true);

        @SuppressWarnings("unchecked")
        ListItem<SnakeSegment> current = (ListItem<SnakeSegment>) headField.get(segments);
        SnakeSegment lastSegment = null;

        while (current != null) {
            lastSegment = (SnakeSegment) keyField.get(current);
            current = (ListItem<SnakeSegment>) nextField.get(current);
        }

        SnakeSegment finalLastSegment = lastSegment;
        assertTrue(lastSegment instanceof BodySegment, emptyContext(),
            r -> "GROW should add a BodySegment, but added: " + finalLastSegment);
    }

    // Helpers
    private static MyLinkedList<Object> createList(List<Object> elements) throws ReflectiveOperationException {
        Field headField = MyLinkedList.class.getDeclaredField("head");
        headField.setAccessible(true);

        Field sizeField = MyLinkedList.class.getDeclaredField("size");
        sizeField.setAccessible(true);

        Field nextField = ListItem.class.getDeclaredField("next");
        nextField.setAccessible(true);

        MyLinkedList<Object> list = new MyLinkedList<>();
        ListItem<Object> prev = null;
        for (Object item : elements) {
            ListItem<Object> node = new ListItem<>(item);
            if (prev == null) {
                headField.set(list, node);
            } else {
                nextField.set(prev, node);
            }
            prev = node;
        }
        sizeField.setInt(list, elements.size());
        return list;
    }

    private static void assertListMatchesReferences(
        MyLinkedList<Object> list, List<Object> expectedReferences, Context context)
        throws ReflectiveOperationException {
        Field headField = MyLinkedList.class.getDeclaredField("head");
        headField.setAccessible(true);

        Field sizeField = MyLinkedList.class.getDeclaredField("size");
        sizeField.setAccessible(true);

        Field nextField = ListItem.class.getDeclaredField("next");
        nextField.setAccessible(true);

        Field keyField = ListItem.class.getDeclaredField("key");
        keyField.setAccessible(true);

        @SuppressWarnings("unchecked")
        ListItem<Object> current = (ListItem<Object>) headField.get(list);

        for (int i = 0; i < expectedReferences.size(); i++) {
            final int index = i;
            assertNotNull(current, context,
                r -> "List has fewer elements than expected (stopped at index %d).".formatted(index));
            assertSame(expectedReferences.get(i), keyField.get(current), context,
                r -> "Element at index %d does not match expected object identity!".formatted(index));
            current = (ListItem<Object>) nextField.get(current);
        }

        assertNull(current, context, r -> "List contains more elements than expected!");
        assertEquals(expectedReferences.size(), sizeField.getInt(list), context,
            r -> "The list does not have the correct size.");
    }

    private static void assertSingleElementList(
        MyLinkedList<Object> list, Object expectedElement, Context context)
        throws ReflectiveOperationException {
        Field headField = MyLinkedList.class.getDeclaredField("head");
        headField.setAccessible(true);

        Field sizeField = MyLinkedList.class.getDeclaredField("size");
        sizeField.setAccessible(true);

        Field keyField = ListItem.class.getDeclaredField("key");
        keyField.setAccessible(true);

        Field nextField = ListItem.class.getDeclaredField("next");
        nextField.setAccessible(true);

        @SuppressWarnings("unchecked")
        ListItem<Object> head = (ListItem<Object>) headField.get(list);

        assertNotNull(head, context,
            r -> "The head of the list should not be null after adding an element.");
        assertSame(expectedElement, keyField.get(head), context,
            r -> "The added element should become the head of the list.");
        assertNull(nextField.get(head), context,
            r -> "The only element in the list should not have a next element.");
        assertEquals(1, sizeField.getInt(list), context,
            r -> "The size of the list should be 1 after adding an element to an empty list.");
    }

    public static Stream<Arguments> provideTestAdd() {
        return Stream.of(
            addCase(List.of(1, 2, 3, 4, 5, 6), 3),
            addCase(List.of(1, 2), 42),
            addCase(List.of(42, 69, 420), 666)
        );
    }

    private static Arguments addCase(List<Object> invoked, Object expectedElement) {
        List<Object> expectedList = new ArrayList<>(invoked);
        expectedList.add(expectedElement);
        return Arguments.of(invoked, expectedElement, List.copyOf(expectedList));
    }
}
