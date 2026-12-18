package interviewtest.bnp;

import java.util.HashMap;
import java.util.Map;

/**
 *  Pick output:
 *  - As the code stands it will not compile
 *  - As the code stands the output will be 1
 *  - As the code stands the output will be 2
 *  - As the code stands the output will be 3   ---------- this selected
 */
public class MapEQ {

    public static void main(String[] args) {
        Map<WorkDay, String> m = new HashMap<WorkDay, String>();
        WorkDay t1 = new WorkDay("Monday");
        WorkDay t2 = new WorkDay("Monday");
        WorkDay t3 = new WorkDay("Tuesday");
        m.put(t1, "travel");
        m.put(t2, "play");
        m.put(t3, "work");
        System.out.println(m.size());
    }
}

class WorkDay {
    String day;

    WorkDay(String d) {
        day = d;
    }

    public boolean equals(Object o) {
        return ((WorkDay) o).day == this.day;
    }
}
