package interviewtest.barclarys;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class ActualTest_09 {
    public static void main(String[] args) {
        TreeMap<String, Double> hack = new TreeMap<String, Double>();
        hack.put("John", new Double(76.5));
        hack.put("Mike", new Double(87.3));
        hack.put("Alice", new Double(78.2));
        hack.put("Bob", new Double(73.4));
        Set<?> set = hack.entrySet();
        Iterator<?> i = set.iterator();
        while(i.hasNext()) {
            Map.Entry me = (Map.Entry) i.next();
            System.out.print(me.getKey() + ": " );
            System.out.println(me.getValue());
        }
        double percentage = (hack.get("Mike")).doubleValue();
        hack.put("Mike", new Double(percentage));
        System.out.println("Paul's new balance: " + hack.get("Mike"));
    }
}
