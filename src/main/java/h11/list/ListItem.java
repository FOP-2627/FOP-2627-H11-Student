package h11.list;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

@DoNotTouch
public class ListItem<T> {
    T key;
    ListItem<T> next;

    /**
     * Creates a new list item with the specified key.
     *
     * @param key the key stored in this list item
     */
    public ListItem(T key){
        this.key = key;
        next = null;
    }
}
