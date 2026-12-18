package interviewtest.jp;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

public class LastNonRepitiveChar {

    public static void main(String[] args) {

        String str = "sandipp";
        char[] dataStr = str.toCharArray();
        Map<String, Integer> resultMap = new LinkedHashMap<>();

        for (int i=0; i<dataStr.length; i++) {

        }

        // Get String Value.
        // Convert the String Value to Char Array.
        // Declare Integer count.
        // Declare a Map with Key=Char and Value=Count.
        // Iterate the Char Array and Check if the Current Char is in MAP then increase the count for that Char and update in MAP.VALUE.
            // S, count++
        // Else S, 1
        // Iterate the Map and last character with the Value = 1 will be the Last non-repititive char.


        // Predefine ordering of name.
        // Sandeep - 1
        // Rohan - 2
        // Amit - 3
        // Arun - 4
        // store in Memory
        // accept - list of name - and return in order by rank in Map.
        // Amit, Rohan -> Rohan, Amit.

        // Store in Map<String,Integer>
        // Get List of Name.
        // Iterate the given List and compare with Map<Key>


        System.out.println("Current Date: " + new Date());
        System.out.println("Current Date (String): " + new Date().toString());

    }
}
