package interviewprep.topics.immutable;

import java.util.HashMap;
import java.util.Iterator;

/**
 * Source: https://www.journaldev.com/129/how-to-create-immutable-class-in-java
 *
 * An immutable class is good for caching purposes because you don't have to worry about the value changes.
 * Another benefit of immutable class is that it is inherently thread-safe, so you don't have to worry about
 * thread safety in case of multi-threaded environment.
 *
 * Steps to create an immutable class
 *  1. Declare the class as final so it can't be extended.
 *  2. Make all fields private so that direct access is not allowed.
 *  3. Don't provide setter methods for variables.
 *  4. Make all mutable fields final so that its value can be assigned only once.
 *  5. Initialize all the fields via a constructor performing deep copy.
 *  6. Perform cloning of objects in the getter methods to return a copy rather than returning the actual object reference.
 */
public final class FinalClassExample_03 {
    private final int id;
    private final String name;
    private final HashMap<String, String> testMap;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /**
     * Accessor function for mutable objects.
     */
    public HashMap<String, String> getTestMap() {
        //return testMap; // For Shallow Copy
        return (HashMap<String, String>) testMap.clone();
    }

    /**
     * Constructor performing Deep Copy
     * @param i
     * @param n
     * @param hm
     */
    public FinalClassExample_03(int i, String n, HashMap<String, String> hm) {
        System.out.println("Performing Deep Copy for Object initialization");
        this.id = i;
        this.name = n;
        HashMap<String, String> tempMap = new HashMap<String, String>();
        String key;
        Iterator<String> it = hm.keySet().iterator();
        while (it.hasNext()) {
            key = it.next();
            tempMap.put(key, hm.get(key));
        }
        this.testMap = tempMap;
    }

    /**
     * Constructor performing Shallow Copy
     * @param i
     * @param n
     * @param hm
     */
    /*public FinalClassExample_03(int i, String n, HashMap<String,String> hm) {
        System.out.println("Performing Shallow Copy for Object initialization");
        this.id = i;
        this.name = n;
        this.testMap = hm;
    }*/

    /**
     * To test the consequences of Shallow Copy and how to avoid it with Deep Copy for creating immutable classes.
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("-----------------------------------------------------------------------");
        HashMap<String, String> h1 = new HashMap<String, String>();
        h1.put("1", "first");
        h1.put("2", "two");
        String s = "original";
        int i=10;

        FinalClassExample_03 ce = new FinalClassExample_03(i,s,h1);
        System.out.println("Object created. Now checking whether it's copy by field or reference.");
        System.out.println("-----------------------------------------------------------------------");

        // Let's see whether its copy by field or reference
        System.out.println("s==ce.getName(): " + (s == ce.getName()));
        System.out.println("h1==ce.getTestMap(): " + (h1 == ce.getTestMap()));

        //print the ce values
        System.out.println("ce id: " + ce.getId());
        System.out.println("ce name: " + ce.getName());
        System.out.println("ce testMap: " + ce.getTestMap());

        // change the local variable values
        i = 20;
        s = "modified";
        h1.put("3", "third");

        // print the values again
        System.out.println("ce id after local variable change: " + ce.getId());
        System.out.println("ce name after local variable change: " + ce.getName());
        System.out.println("ce testMap after local variable change: " + ce.getTestMap());

        HashMap<String, String> hmTest = ce.getTestMap();
        hmTest.put("4", "new");
        System.out.println("ce testMap after changing variable from accessor methods: " + ce.getTestMap());
    }

    /**
     * Why Deep Copy is important for Immutability ?
     *  Let's comment the constructor providing DEEP COPY and uncomment the constructor providing a shallow copy.
     *  Also, uncomment the return statement in the getTestMap() method that returns the actual object reference.
     *  Run the program after all the changes are done. It will produce the following output.
     *
     *  As you can see from the output, HashMap values got changed because of shallow copy in the constructor.
     *  It's happening because of the direct reference to the original object in the getter function.
     *  That's all for an immutable class in Java. We also learned the importance of deep copy for immutable classes.
     *
     *  If the immutable class has a lot of attributes and some of them are optional, we can use builder pattern to create immutable classes.
     *
     */
}
