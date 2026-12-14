package h11.pub;

import h11.list.MyLinkedList;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

import static h11.Helper.getListElements;
import static h11.Helper.listWriter;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class SnakeMovementTest {

    // H11.2.1
    @Tag("H11.2.1")
    @Test
    public void iteratorAnonymousClassTest() {
        MyLinkedList<Object> test = new MyLinkedList<>();
        Iterator<Object> iterator = test.iterator();

        assertNotNull(iterator, emptyContext(), r -> "iterator() must not return null.");
        assertTrue(
            iterator.getClass().isAnonymousClass(),
            emptyContext(),
            r -> "iterator() should return an instance of an anonymous class."
        );
    }

    @Tag("H11.2.1")
    @ParameterizedTest
    @MethodSource("provideTestNext")
    public void iteratorHasNextTest(List<Object> invoked) {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);
        Iterator<Object> iterator = test.iterator();

        assertEquals(
            !invoked.isEmpty(),
            iterator.hasNext(),
            context,
            r -> "hasNext() does not correctly indicate whether another element is available."
        );
    }

    @Tag("H11.2.1")
    @ParameterizedTest
    @MethodSource("provideTestNext")
    public void iteratorNextCorrectOrderTest(List<Object> invoked) {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);
        Iterator<Object> iterator = test.iterator();

        for (Object expected : invoked) {
            assertTrue(
                iterator.hasNext(),
                context,
                r -> "hasNext() returned false before all elements were traversed."
            );
            assertSame(
                expected,
                iterator.next(),
                context,
                r -> "next() did not return the exact key reference of the current list element."
            );
        }

        assertFalse(
            iterator.hasNext(),
            context,
            r -> "Iterator should point past the last element after all calls to next()."
        );
    }

    @Tag("H11.2.1")
    @ParameterizedTest
    @MethodSource("provideTestNextEmpty")
    public void iteratorNextExceptionTest(List<Object> invoked) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);
        Iterator<Object> iterator = test.iterator();

        while (iterator.hasNext()) {
            iterator.next();
        }

        List<Object> elementsBefore = getListElements(test);
        int sizeBefore = getInternalSize(test);

        assertThrows(
            NoSuchElementException.class,
            iterator::next,
            context,
            r -> "next() should throw NoSuchElementException when no element is available."
        );

        assertFalse(
            iterator.hasNext(),
            context,
            r -> "hasNext() should remain false after next() threw NoSuchElementException."
        );
        assertSameElements(
            elementsBefore,
            getListElements(test),
            context,
            "The list elements must not be modified when next() throws NoSuchElementException."
        );
        assertEquals(
            sizeBefore,
            getInternalSize(test),
            context,
            r -> "The list size must not be modified when next() throws NoSuchElementException."
        );
    }


    // H11.2.4
    @Tag("H11.2.4")
    @ParameterizedTest
    @MethodSource("provideInvalidGetIndices")
    public void moveOutOfBoundsTest(List<Object> invoked, int index) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .add("index", index)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);
        List<Object> elementsBefore = getListElements(test);
        int sizeBefore = getInternalSize(test);

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> test.moveLastToIndex(index),
            context,
            r -> "moveLastToIndex(" + index + ") should throw an IndexOutOfBoundsException."
        );

        assertSameElements(
            elementsBefore,
            getListElements(test),
            context,
            "The list must not be modified when moveLastToIndex(" + index + ") throws IndexOutOfBoundsException."
        );
        assertEquals(
            sizeBefore,
            getInternalSize(test),
            context,
            r -> "The list size must not be modified when moveLastToIndex(" + index + ") throws IndexOutOfBoundsException."
        );
    }

    @Tag("H11.2.4")
    @ParameterizedTest
    @MethodSource("provideMoveLastUnchanged")
    public void moveLastToIndexUnchangedTest(List<Object> invoked, int index) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .add("index", index)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);
        List<Object> before = getListElements(test);

        test.moveLastToIndex(index);

        List<Object> after = getListElements(test);
        assertSameElements(
            before,
            after,
            context,
            "The list should remain unchanged for index " + index + "."
        );
        assertEquals(
            invoked.size(),
            getInternalSize(test),
            context,
            r -> "The list size should remain unchanged."
        );
    }

    @Tag("H11.2.4")
    @ParameterizedTest
    @MethodSource("provideMoveLastRemove")
    public void moveLastToIndexRemovesLastTest(List<Object> invoked, int index, List<Object> expected) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .add("index", index)
            .add("expected", expected)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);

        test.moveLastToIndex(index);

        List<Object> actual = getListElements(test);
        assertSameElements(
            expected,
            actual,
            context,
            "The last element was not removed correctly or the list linkage was damaged."
        );
        assertEquals(
            expected.size(),
            getInternalSize(test),
            context,
            r -> "The list size should remain unchanged after moving an element."
        );
    }

    @Tag("H11.2.4")
    @ParameterizedTest
    @MethodSource("provideMoveLastToHead")
    public void moveLastToIndexZeroTest(List<Object> invoked, List<Object> expected) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .add("expected", expected)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);

        test.moveLastToIndex(0);

        List<Object> actual = getListElements(test);
        assertSameElements(
            expected,
            actual,
            context,
            "The last element was not inserted correctly at index 0."
        );
        assertEquals(
            expected.size(),
            getInternalSize(test),
            context,
            r -> "The list size should remain unchanged after moving an element."
        );
    }

    @Tag("H11.2.4")
    @ParameterizedTest
    @MethodSource("provideMoveLastToValidIndex")
    public void moveLastToIndexTest(List<Object> invoked, int index, List<Object> expected) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .add("index", index)
            .add("expected", expected)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);

        test.moveLastToIndex(index);

        List<Object> actual = getListElements(test);
        assertSameElements(
            expected,
            actual,
            context,
            "The last element was not inserted correctly at index " + index + " or the remaining order was changed."
        );
        assertEquals(
            expected.size(),
            getInternalSize(test),
            context,
            r -> "The list size should remain unchanged after moving an element."
        );
    }

    // Helpers
    private static int getInternalSize(MyLinkedList<?> list) throws ReflectiveOperationException {
        Field sizeField = MyLinkedList.class.getDeclaredField("size");
        sizeField.setAccessible(true);
        return sizeField.getInt(list);
    }

    private static void assertSameElements(
        List<Object> expected, List<Object> actual, Context context, String message) {
        assertEquals(expected.size(), actual.size(), context, r -> message);
        for (int i = 0; i < expected.size(); i++) {
            assertSame(expected.get(i), actual.get(i), context, r -> message);
        }
    }

    private static Arguments moveLastCase(List<Object> invoked, int targetIndex) {
        List<Object> expected = new ArrayList<>(invoked);
        Object last = expected.remove(expected.size() - 1);
        expected.add(targetIndex, last);
        return Arguments.of(invoked, targetIndex, List.copyOf(expected));
    }

    private static Arguments moveLastToHeadCase(List<Object> invoked) {
        List<Object> expected = new ArrayList<>(invoked);
        Object last = expected.remove(expected.size() - 1);
        expected.add(0, last);
        return Arguments.of(invoked, List.copyOf(expected));
    }

    private static Stream<Arguments> provideTestNext() {
        return Stream.of(
            Arguments.of(List.of()),
            Arguments.of(List.of(42)),
            Arguments.of(List.of(42, 69)),
            Arguments.of(List.of(1, 2, 3))
        );
    }

    private static Stream<Arguments> provideTestNextEmpty() {
        return Stream.of(
            Arguments.of(List.of()),
            Arguments.of(List.of(1)),
            Arguments.of(List.of(1, 2)),
            Arguments.of(List.of(1, 2, 3))
        );
    }

    private static Stream<Arguments> provideInvalidGetIndices() {
        return Stream.of(
            Arguments.of(List.of(), -1),
            Arguments.of(List.of(), 0),

            Arguments.of(List.of(1), -1),
            Arguments.of(List.of(1), 1),

            Arguments.of(List.of(1, 2, 3), -1),
            Arguments.of(List.of(1, 2, 3), 3),
            Arguments.of(List.of(1, 2, 3), 4),

            Arguments.of(List.of(1, 2, 3, 4, 5), -1),
            Arguments.of(List.of(1, 2, 3, 4, 5), 5)
        );
    }

    public static Stream<Arguments> provideMoveLastUnchanged() {
        return Stream.of(
            Arguments.of(List.of(42), 0),
            Arguments.of(List.of(1, 2), 1),
            Arguments.of(List.of(1, 2, 3), 2),
            Arguments.of(List.of(1, 2, 3, 4, 5), 4)
        );
    }

    public static Stream<Arguments> provideMoveLastRemove() {
        return Stream.of(
            moveLastCase(List.of(1, 2), 0),
            moveLastCase(List.of(1, 2, 3), 0),
            moveLastCase(List.of(1, 2, 3, 4), 0)
        );
    }

    public static Stream<Arguments> provideMoveLastToHead() {
        return Stream.of(
            moveLastToHeadCase(List.of(1, 2)),
            moveLastToHeadCase(List.of(1, 2, 3)),
            moveLastToHeadCase(List.of(10, 20, 30, 40))
        );
    }

    public static Stream<Arguments> provideMoveLastToValidIndex() {
        return Stream.of(
            moveLastCase(List.of(1, 2, 3), 1),
            moveLastCase(List.of(1, 2, 3, 4), 1),
            moveLastCase(List.of(1, 2, 3, 4), 2),
            moveLastCase(List.of(10, 20, 30, 40, 50), 2),
            moveLastCase(List.of(10, 20, 30, 40, 50), 3)
        );
    }
}
