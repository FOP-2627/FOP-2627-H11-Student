package h11.pub;

import h11.list.ListItem;
import h11.list.MyLinkedList;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.SpoonUtils;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtType;
import spoon.reflect.visitor.filter.TypeFilter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static h11.Helper.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class DetachFruitTest {

    private static final CtType<?> MY_LINKED_LIST_TYPE = SpoonUtils.getType("h11.list.MyLinkedList");

    // H11.4.1
    @Tag("H11.4.1")
    @ParameterizedTest
    @MethodSource("provideDeletePredMatchesTest")
    public void deletePredMatchesTestsEveryElement(List<Object> invoked) throws ReflectiveOperationException {
        Context context = contextBuilder()
            .add("invoked", invoked)
            .build();

        MyLinkedList<Object> test = listWriter(invoked);
        List<Object> testedElements = new ArrayList<>();

        Predicate<Object> pred = element -> {
            testedElements.add(element);
            return false;
        };

        MyLinkedList<Object> deleted = test.deletePredMatches(pred);

        assertSameElements(
            invoked,
            testedElements,
            context,
            "deletePredMatches() must test every list element in order with pred.test(...)."
        );
        assertSameElements(
            invoked,
            getListElements(test),
            context,
            "Original list must remain unchanged when predicate always returns false."
        );
        assertEquals(
            invoked.size(),
            getInternalSize(test),
            context,
            r -> "Original list size must remain unchanged when predicate always returns false."
        );
        assertTrue(
            getListElements(deleted).isEmpty(),
            context,
            r -> "Returned list must be empty when no elements match."
        );
        assertEquals(
            0,
            getInternalSize(deleted),
            context,
            r -> "Returned list size must be 0 when no elements match."
        );
    }

    @Tag("H11.4.1")
    @Test
    public void deletePredMatchesHeadTest() throws ReflectiveOperationException {
        Context context = emptyContext();

        List<Object> initial = List.of(1, 2, 3);
        MyLinkedList<Object> test = listWriter(initial);

        Field headField = MyLinkedList.class.getDeclaredField("head");
        headField.setAccessible(true);

        Field nextField = ListItem.class.getDeclaredField("next");
        nextField.setAccessible(true);

        ListItem<?> oldHead = (ListItem<?>) headField.get(test);
        ListItem<?> oldNext = (ListItem<?>) nextField.get(oldHead);

        MyLinkedList<Object> deleted = test.deletePredMatches(element -> element == initial.get(0));

        ListItem<?> newHead = (ListItem<?>) headField.get(test);

        assertSame(
            oldNext,
            newHead,
            context,
            r -> "When the head matches the predicate, head must be updated to the following ListItem."
        );
        assertSameElements(
            List.of(initial.get(1), initial.get(2)),
            getListElements(test),
            context,
            "The matching head element was not correctly removed."
        );
        assertEquals(
            2,
            getInternalSize(test),
            context,
            r -> "The original list size must decrease by 1."
        );
        assertSameElements(
            List.of(initial.get(0)),
            getListElements(deleted),
            context,
            "The returned list must contain the removed head element."
        );
        assertEquals(
            1,
            getInternalSize(deleted),
            context,
            r -> "The returned list size must be 1."
        );
    }

    @Tag("H11.4.1")
    @Test
    public void deletePredMatchesMiddleTest() throws ReflectiveOperationException {
        Context context = emptyContext();

        List<Object> initial = List.of(1, 2, 3);
        MyLinkedList<Object> test = listWriter(initial);

        Field headField = MyLinkedList.class.getDeclaredField("head");
        headField.setAccessible(true);

        Field nextField = ListItem.class.getDeclaredField("next");
        nextField.setAccessible(true);

        ListItem<?> head = (ListItem<?>) headField.get(test);
        ListItem<?> removed = (ListItem<?>) nextField.get(head);
        ListItem<?> successor = (ListItem<?>) nextField.get(removed);

        MyLinkedList<Object> deleted = test.deletePredMatches(element -> element == initial.get(1));

        ListItem<?> newNext = (ListItem<?>) nextField.get(head);

        assertSame(
            successor,
            newNext,
            context,
            r -> "The previous ListItem must point to the successor of the removed element."
        );
        assertSameElements(
            List.of(initial.get(0), initial.get(2)),
            getListElements(test),
            context,
            "The matching element inside the list was not correctly removed."
        );
        assertEquals(
            2,
            getInternalSize(test),
            context,
            r -> "The original list size must decrease by 1."
        );
        assertSameElements(
            List.of(initial.get(1)),
            getListElements(deleted),
            context,
            "The returned list must contain the removed middle element."
        );
        assertEquals(
            1,
            getInternalSize(deleted),
            context,
            r -> "The returned list size must be 1."
        );
    }

    @Tag("H11.4.1")
    @Test
    public void deletePredMatchesConsecutiveTest() throws ReflectiveOperationException {
        Context context = emptyContext();

        List<Object> initial = List.of(1, 2, 3, 4);
        MyLinkedList<Object> test = listWriter(initial);

        MyLinkedList<Object> deleted = test.deletePredMatches(
            element -> element == initial.get(1) || element == initial.get(2)
        );

        assertSameElements(
            List.of(initial.get(0), initial.get(3)),
            getListElements(test),
            context,
            "Consecutive matching elements were not correctly removed from the original list."
        );
        assertEquals(
            2,
            getInternalSize(test),
            context,
            r -> "The original list size must decrease by 2."
        );
        assertSameElements(
            List.of(initial.get(1), initial.get(2)),
            getListElements(deleted),
            context,
            "The returned list must contain all deleted elements in their original order."
        );
        assertEquals(
            2,
            getInternalSize(deleted),
            context,
            r -> "The returned list size must be 2."
        );
    }

    @Tag("H11.4.1")
    @Test
    public void deletePredMatchesSizeAndReturnTest() throws ReflectiveOperationException {
        Context context = emptyContext();

        List<Object> initial = List.of(1, 2, 3, 4, 5);
        MyLinkedList<Object> test = listWriter(initial);
        int oldSize = getInternalSize(test);

        MyLinkedList<Object> deleted = test.deletePredMatches(
            element -> element == initial.get(1)
                || element == initial.get(2)
                || element == initial.get(4)
        );

        assertEquals(
            oldSize - 3,
            getInternalSize(test),
            context,
            r -> "size must be decreased by exactly one for every removed element."
        );
        assertEquals(
            3,
            getInternalSize(deleted),
            context,
            r -> "The returned list size must equal the number of removed elements."
        );
        assertSameElements(
            List.of(initial.get(1), initial.get(2), initial.get(4)),
            getListElements(deleted),
            context,
            "deletePredMatches() must return a new list containing the keys of all matching elements."
        );
        assertSameElements(
            List.of(initial.get(0), initial.get(3)),
            getListElements(test),
            context,
            "The original list contains incorrect elements after deletion."
        );
    }

    @Tag("H11.4.1")
    @Test
    public void deletePredMatchesDoesNotUseRemoveAtTest() {
        assertNoCallInCallTree(getMethod("deletePredMatches"), "removeAt", new HashSet<>());
    }

    @Tag("H11.4.1")
    @Test
    public void testIterativeVA6() {
        testNoRecursionInCallTree(getMethod("deletePredMatches"), new HashSet<>());
    }

    // Helper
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

    private static void assertNoCallInCallTree(
        CtMethod<?> method, String forbiddenMethodName, Set<CtMethod<?>> visited) {
        if (!visited.add(method)) {
            return;
        }
        for (CtInvocation<?> invocation : method.getElements(new TypeFilter<>(CtInvocation.class))) {
            assertFalse(
                invocation.getExecutable().getSimpleName().equals(forbiddenMethodName),
                emptyContext(),
                r -> "deletePredMatches() must not call " + forbiddenMethodName + "()."
            );
            if (invocation.getExecutable().getDeclaration() instanceof CtMethod<?> calledMethod
                && calledMethod.getDeclaringType() != null
                && calledMethod.getDeclaringType().equals(MY_LINKED_LIST_TYPE)) {
                assertNoCallInCallTree(calledMethod, forbiddenMethodName, visited);
            }
        }
    }

    private static Stream<Arguments> provideDeletePredMatchesTest() {
        return Stream.of(
            Arguments.of(List.of()),
            Arguments.of(List.of(1)),
            Arguments.of(List.of(1, 2, 3)),
            Arguments.of(List.of(10, 20, 30, 40, 50))
        );
    }
}
