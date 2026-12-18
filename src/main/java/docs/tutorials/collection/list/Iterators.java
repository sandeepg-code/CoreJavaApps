package docs.tutorials.collection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

/**
 * The Iterator returned by List's iterator operation returns the elements of the list in proper sequence. List also provides
 * a richer iterator, called a ListIterator, which allows you to traverse the list in either direction, modify the list during
 * iteration, and obtain the current position of the iterator.
 *
 * The three methods that ListIterator inherits from Iterator (hasNext(), next() and remove()) do exactly the same thing in both
 * interfaces. The hasPrevious() and the previous() operations are exact analogues of hasNext() and next().
 */
public class Iterators {

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Kiran");
        names.add("Rahul");
        names.add("Urvaksh");
        names.add("Tenzin");
        names.add("Praveen");
        names.add("Binoy");
        System.out.println(names);

        //listIteratorDemo(names);

        //System.out.println( indexOfDemo(names, "Tenzin") );

        replaceDemo(names, "Binoy", Arrays.asList("Sumeet", "Neelam"));
        System.out.println( names );
    }

    /**
     * The argument to listIterator().
     * listIterator(): with no arguments returns a ListIterator positioned at the beginning of the list.
     * listIterator(int): with "int" argument returns a ListIterator positioned at the specified index.
     *
     * The index refers to the element that would be returned by an initial call to next(). An initial call to previous()
     * would return the element whose index was index-1.
     * In a list of length n, there are n+1 valid values for index, from 0 to n, inclusive.
     *
     * @param names
     */
    public static void listIteratorDemo(List<String> names) {
        System.out.println("---- ListIterator the list of names. ----");
        System.out.println("====> ITERATING PREVIOUS ELEMENTS");
        for (ListIterator<String> it = names.listIterator(names.size()); it.hasPrevious();) {
            System.out.print("\t"+it.previous());
        }
        System.out.println("\n====> ITERATING PREVIOUS ELEMENTS");
        for (ListIterator<String> it = names.listIterator(); it.hasNext();) {
            System.out.print("\t"+it.next());
        }
        System.out.println("\n---- Done ListIterator the list of names. ----");
    }

    /**
     * The nextIndex() method returns the index of the element that would be returned by a subsequent call to next().
     * The previousIndex() method returns the index of the element that would be returned by a subsequent call to previous().
     *
     * The number returned by nextIndex() is always one greater than the number returned by previousIndex(). This implies the behaviour
     * of the two boundary cases:
     *      1) a call to previousIndex() when the cursor is before the initial element returns -1
     *      2) a call to nextIndex() when the cursor is after the final element returns list.size().
     *
     * @param names
     */
    public static int indexOfDemo(List<String> names, String name) {
        int position = -1;
        for ( ListIterator<String> it = names.listIterator(); it.hasNext(); )
            if (name == null ? it.next() == null : name.equals(it.next()))
                position = it.previousIndex();
            //else
                //System.out.println("Element not found.");
        System.out.println(name + " is positioned at " + position + " in a given List.");

        /**
         * The indexOf() method returns it.previousIndex() even though it is traversing the list in the forward direction. The
         * reason is that it.nextIndex() would return the index of the element we are about to examine, and we want to return the index
         * of the element we just examined.
         */
        return position;
    }

    /**
     * The add() method inserts a new element into the list immediately before the current cursor position.
     *
     * @param list
     * @param val
     * @param newVals
     * @param <String>
     */
    public static <String> void replaceDemo(List<String> list, String val, List<? extends String> newVals) {
        System.out.println("Request to replace -- " + val + " -- from existing list with -- " + newVals);
       for (ListIterator<String> it = list.listIterator(); it.hasNext(); ) {
           if (val == null ? it.next() == null : val.equals(it.next())) {
               it.remove();
               for (String s : newVals) {
                   it.add(s);
               }
           }
       }
    }
}
