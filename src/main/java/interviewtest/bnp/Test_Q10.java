package interviewtest.bnp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * What is the output at Location 1 and Location 2.
 *  - 2 2 1
 */
public class Test_Q10 {

    public static void main(String[] args) {

        CreditCard c1 = new CreditCard(1234);
        CreditCard c2 = new CreditCard(1234);

        List<CreditCard> cList = new ArrayList<>();
        cList.add(c1);
        cList.add(c2);
        System.out.println("Location 1: " + cList.size());

        Set<CreditCard> cSet = new HashSet<>();
        cSet.add(c1);
        cSet.add(c2);
        System.out.println("Location 2: " + cSet.size());


        Set<CreditCard> cSet2 = new HashSet<>();
        cSet2.add(c1);
        cSet2.add(c1);
        System.out.println("Location 3: " + cSet2.size());
    }
}

class CreditCard {

    public int number;

    public CreditCard(int number) {
        this.number = number;
    }
}
