package docs.tutorials.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * The basic positional access operations are get(), set(), add() and remove(). (The set() and remove() operations return the
 * old value that is being overwritten or removed.)
 * Other operations (indexOf() and lastIndexOf()) return the first or last index of the specified element in the list.
 */
public class PositionalAccessAndSearchOperations {

    public static void main(String[] args) {
        int SWAP_1 = 0;
        int SWAP_2 = 2;
        List<String> names = new ArrayList<>();
        names.add("Kiran");
        names.add("Rahul");
        names.add("Urvaksh");
        names.add("Tenzin");
        names.add("Praveen");
        System.out.println(names);

        swap(names, SWAP_1,SWAP_2);
        shuffle(names,new Random());
        shuffle(names);
        shuffleFromArrayClass(names);

    }

    /**
     * Here's a little method to swap two indexed values in a List.
     * There's a big difference. This is a polymorphic algorithm: It swaps two elements in any List, regardless of its implementation type.
     * @param a
     * @param i
     * @param j
     * @param <E>
     */
    public static <E> void swap(List<E> a, int i, int j) {
        System.out.println("Calling the swap()... for places - " + i +", " + j);
        E tmp = a.get(i);
        a.set(i, a.get(j));
        a.set(j, tmp);
        System.out.println("Swapped:=====> " +a);
    }


    /**
     * Here's another algorithm that uses the preceding swap() method.
     * This algorithm, which is included in the Java platform's Collections class, randomly permutes the specified list using the specified source of randomness.
     * It's a bit subtle: It runs up the list from the bottom, repeatedly swapping a randomly selected element into the current position.
     * @param list
     * @param rnd
     */
    public static void shuffle(List<?> list, Random rnd) {
        System.out.println("Calling custom written shuffle()... ");
        for (int i=list.size(); i>1; i--) {
            swap(list, i-1, rnd.nextInt(i));
        }
        System.out.println("Custom SHUFFLED:=====> " + list);
    }

    /**
     *  This algorithm, which is included in the Java platform's Collections Class, randomly permutes the specified list using the specified source of randomness.
     *  It's a bit subtle: It runs up the list from the bottom, repeatedly swapping a randomly selected element into the current position. Unlike most naive attempts at shuffling,
     *  it's fair (All permutations occur with equal likelihood, assuming an unbiased source of randomness) and fast (requiring exactly list.size()-1 swaps).
     */
    public static void shuffle (List<String> list) {
        System.out.println("Calling Collections.shuffle() . . .");
        Collections.shuffle(list, new Random());
        System.out.println("Using Collections SHUFFLED:=====> " + list);
    }

    /**
     * In fact, this program can be made even shorter and faster.
     * The Arrays class has a static factory method called asList, which allows an array to be viewed as a List. This method does not copy the array.
     * Changes in the List write through to the array and vice-versa. The resulting List is not a general-purpose List implementation, because it doesn't
     * implement the (optional) add() and remove() operations: Arrays are not resizeable.
     * Taking advantage of Arrays.asList() and calling the library version of shuffle, which uses a default source of randomness, you get the following tiny
     * program whose behaviour is identical to the previous program.
     */
    public static void shuffleFromArrayClass(List<String> list) {
        System.out.println("Calling Collections.shuffle() . . .");
        Collections.shuffle(list);
        System.out.println("Using Collections SHUFFLED which use Array:=====> " + list);
    }
}
