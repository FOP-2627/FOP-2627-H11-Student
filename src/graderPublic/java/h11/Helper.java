package h11;

import h11.list.ListItem;
import h11.list.MyLinkedList;
import org.tudalgo.algoutils.tutor.general.SpoonUtils;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.code.CtLoop;
import spoon.reflect.declaration.CtElement;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtType;
import spoon.reflect.visitor.Filter;
import spoon.reflect.visitor.filter.TypeFilter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

public class Helper {

    public static final CtType<?> CT_TYPE = SpoonUtils.getType("h11.list.MyLinkedList");

    public static CtMethod<?> getMethod(String name) {
        Filter<CtElement> filter = e -> e instanceof CtMethod<?> m && m.getSimpleName().equals(name);
        return CT_TYPE.filterChildren(filter).first();
    }

    public static void testNoRecursionInCallTree(CtMethod<?> method, Set<CtMethod<?>> currentPath) {
        if (!currentPath.add(method)) {
            fail(emptyContext(), r -> "The ‘%s’ method is not strictly iterative!".formatted(method.getSimpleName()));
        }

        method.filterChildren(
            new TypeFilter<>(CtInvocation.class)
        ).forEach(element -> {
            CtInvocation<?> invocation =
                (CtInvocation<?>) element;

            CtMethod<?> calledMethod =
                (CtMethod<?>) invocation.getExecutable().getDeclaration();

            if (calledMethod != null
                && calledMethod.getDeclaringType() == CT_TYPE) {

                testNoRecursionInCallTree(calledMethod, currentPath);
            }
        });

        currentPath.remove(method);
    }

    public static void testNoLoopsInCallTree(CtMethod<?> method, Set<CtMethod<?>> checkedMethods) {
        if (!checkedMethods.add(method)) {
            return;
        }

        List<CtLoop> loops = method.filterChildren(
            new TypeFilter<>(CtLoop.class)
        ).list();

        Context ctx = contextBuilder()
            .add("Method", method.getSimpleName())
            .add("Number of loops found", loops.size())
            .build();

        assertEquals(
            0,
            loops.size(),
            ctx,
            r -> "The ‘%s’ method is not strictly recursive!"
                .formatted(method.getSimpleName())
        );

        method.filterChildren(
            new TypeFilter<>(CtInvocation.class)
        ).forEach(element -> {
            CtInvocation<?> invocation =
                (CtInvocation<?>) element;

            CtMethod<?> calledMethod =
                (CtMethod<?>) invocation.getExecutable().getDeclaration();

            if (calledMethod != null
                && calledMethod.getDeclaringType() == CT_TYPE) {

                testNoLoopsInCallTree(calledMethod, checkedMethods);
            }
        });
    }

    public static <T> MyLinkedList<T> listWriter(List<T> invoked) {
        MyLinkedList<T> test = new MyLinkedList<>();

        try {

            Field headField = MyLinkedList.class.getDeclaredField("head");
            headField.setAccessible(true);

            Field nextField = ListItem.class.getDeclaredField("next");
            nextField.setAccessible(true);

            Field sizeField = MyLinkedList.class.getDeclaredField("size");
            sizeField.setAccessible(true);

            ListItem<T> head = null;
            ListItem<T> current = null;

            for (T element : invoked) {
                ListItem<T> newItem = new ListItem<>(element);

                if (head == null) {
                    head = newItem;
                    current = newItem;
                } else {
                    nextField.set(current, newItem);
                    current = newItem;
                }
            }

            headField.set(test, head);
            sizeField.setInt(test, invoked.size());

        } catch (Exception e) {
            fail(emptyContext(), r -> "An unexpected exception was thrown: " + e);
        }

        return test;
    }

    public static <T> List<T> getListElements(MyLinkedList<T> list) {
        try {
            Field headField = MyLinkedList.class.getDeclaredField("head");
            headField.setAccessible(true);

            Field nextField = ListItem.class.getDeclaredField("next");
            nextField.setAccessible(true);

            Field keyField = ListItem.class.getDeclaredField("key");
            keyField.setAccessible(true);

            List<T> elements = new ArrayList<>();

            ListItem<T> current = (ListItem<T>) headField.get(list);

            while (current != null) {
                elements.add((T) keyField.get(current));
                current = (ListItem<T>) nextField.get(current);
            }

            return elements;

        } catch (Exception e) {
            fail(emptyContext(), r -> "An unexpected exception was thrown: " + e);
        }

        return null;
    }
}
