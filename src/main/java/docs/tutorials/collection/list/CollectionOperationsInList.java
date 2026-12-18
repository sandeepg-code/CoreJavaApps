package docs.tutorials.collection.list;

import java.util.ArrayList;
import java.util.List;

/**
 * Source: https://docs.oracle.com/javase/tutorial/collections/interfaces/list.html
 */
public class CollectionOperationsInList {

    /**
     * The remove() operation always removes the first occurrence of the specified element from the list.
     * The add() and addAll() operations always append the new element(s) to the end of the list.
     * @param args
     */
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
        names.add("Kiran");
        names.add("Rahul");
        names.add("Urvaksh");
        names.add("Tenzin");
        names.add("Rahul");
        System.out.println(names);
        System.out.println("Removing one element.");
        names.remove("Rahul");
        System.out.println(names);
        System.out.println("Adding one element.");
        names.add("Rahul");
        System.out.println(names);

        List<String> moreNames = new ArrayList<>();
        moreNames.add("Arjun");
        moreNames.add("Sachin");
        moreNames.add("Dharmendra");
        System.out.println("Adding more list of names.");
        names.addAll(moreNames);
        System.out.println(names);
    }

    /**
     * Like the Set Interface, List strengthens the requirements on the equals() and hashCode() methods so that two List Objects can be compared for
     * Logical equality without regards to their implementation classes.
     * Two List Objects are equal if they contain the same elements in the same order.
     */

}
