package book.modernjava8.ch8;

import java.util.*;

public class CollectionFactories {

    public static void main(String[] args) {
        CollectionFactories cFactObj = new CollectionFactories();
        cFactObj.arrayAsList();

        System.out.println();
        cFactObj.ofMethod();

        TreeSet t = new TreeSet();
    }

    public void arrayAsList() {
        System.out.println("In arrayAsList()... ");
        List<String> tmpList = Arrays.asList("Sandeep", "Rahul", "Vishal", "Yogesh", null);
        System.out.println("List Size: " + tmpList.size() + " ** Data: " + tmpList);
    }

    public void ofMethod() {
        System.out.println("In ofMethod()... ");
        //List<String> emp = List.of("Emp1", "Emp2", "Emp3", "Emp4", null); //Exception in thread "main" java.lang.NullPointerException
        List<String> emp = List.of("Emp1", "Emp2", "Emp3", "Emp4");
        System.out.println("List Size: " + emp.size() + " ** Data: " + emp);

        Set<String> empSet = Set.of("empS1","empS2");
        System.out.println("Set Size: " + empSet.size() + " ** Data: " + empSet);

        Map<String, String> empMap = Map.of("k1","v1","k2", "v2", "k3", "v3");
        System.out.println("Map Size: " + empMap.size() + " ** Data: " + empMap);

    }
}
