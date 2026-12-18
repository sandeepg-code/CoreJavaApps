package abacus.cumulative;

public class Cumulative_201to300 {

    public static void main(String[] args) {
        Cumulative_201to300 cumulative201to300 = new Cumulative_201to300();
        cumulative201to300.processFirst50();
        cumulative201to300.processSecond50();
    }

    private void processFirst50() {
        System.out.println("------------------ Processing 201 to 250 :: STARTs ------------------");
        long result = 20100;
        for (int i=201; i<251; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 201 to 250 :: ENDs ------------------");
    }

    private void processSecond50() {
        System.out.println("------------------ Processing 251 to 300 :: STARTs ------------------");
        long result = 31375;
        for (int i=251; i<301; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 251 to 300 :: ENDs ------------------");
    }
}
