package h11.list;

import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Iterator;
import java.util.function.Predicate;

public class MyLinkedList<T> implements Iterable<T> {
    private ListItem<T> head;
    private int size = 0;

    /**
     * Creates an empty linked list.
     */
    @DoNotTouch
    public MyLinkedList(){

    }

    /**
     * Creates a linked list containing the specified object.
     *
     * @param object the object to store as the first element of the list
     */
    @DoNotTouch
    public MyLinkedList(T object){
        head = new ListItem<>(object);
        size ++;
    }

    /**
     * Returns the number of elements in this list.
     * @return the amount of list elements
     */
    @DoNotTouch
    public int getSize() {
        return size;
    }

    @StudentImplementationRequired("H11.1.1")
    public void addIterative(T object){
        org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.1.2")
    public void addRecursive(T object){
        org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.2.2")
    public T getLast(){
        return org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.2.3")
    public T get(int index){
        return org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.2.4")
    public void moveLastToIndex(int index) {
        org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.3.1")
    public T removeAt(int index) {
        return org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.4.1")
    public MyLinkedList<T> deletePredMatches(Predicate<T> pred) {
        return org.tudalgo.algoutils.student.Student.crash();
    }

    @StudentImplementationRequired("H11.2.1")
    @Override
    public @NotNull Iterator<T> iterator() {
        return new Iterator<>() {
            private ListItem<T> current = head;

            @Override
            public boolean hasNext() {
                return org.tudalgo.algoutils.student.Student.crash();
            }

            @Override
            public T next() {
                return org.tudalgo.algoutils.student.Student.crash();
            }
        };
    }
}
