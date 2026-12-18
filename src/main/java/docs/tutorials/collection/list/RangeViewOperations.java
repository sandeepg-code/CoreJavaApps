package docs.tutorials.collection.list;

import java.util.ArrayList;
import java.util.List;

/**
 * The range-view operation, subList(int fromIndex, int toIndex), returns a List view of the portion of this list whose indices range
 * from fromIndex, inclusive, to toIndex, exclusive.
 * This "half-open" range mirrors the typical for loop.
 */
public class RangeViewOperations {

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Kiran");
        names.add("Rahul");
        names.add("Urvaksh");
        names.add("Tenzin");
        names.add("Praveen");
        names.add("Binoy");
        System.out.println(names);

        rangeViewSubListDemo(names);
    }

    public static void rangeViewSubListDemo(List<String> list) {
        System.out.println("Range View Operations - subList() method.");
        System.out.println("====>indexOf() -- Tenzin -- between (1,2): " + list.subList(1,2).indexOf("Tenzin"));
        System.out.println("====>indexOf() -- Tenzin -- between (0,list.size()): " + list.subList(0,list.size()).indexOf("Tenzin"));
        System.out.println("====>lastIndexOf() -- Tenzin -- between (0,list.size()): " + list.subList(0,list.size()).lastIndexOf("Tenzin"));
        System.out.println("List BEFORE sublist(2,4).clear() :: " + list);
        list.subList(2,4).clear();
        System.out.println("List AFTER sublist(2,4).clear() :: " + list);
    }
}
