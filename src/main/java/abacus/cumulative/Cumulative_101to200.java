package abacus.cumulative;

public class Cumulative_101to200 {

    public static void main(String[] args) {
        Cumulative_101to200 cumulative101to200 = new Cumulative_101to200();
        cumulative101to200.processFirst50();
        cumulative101to200.processSecond50();
    }

    private void processFirst50() {
        System.out.println("------------------ Processing 101 to 150 :: STARTs ------------------");
        long result = 5050;
        for (int i=101; i<151; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 101 to 150 :: ENDs ------------------");
    }

    private void processSecond50() {
        System.out.println("------------------ Processing 151 to 200 :: STARTs ------------------");
        long result = 11325;
        for (int i=151; i<201; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 151 to 200 :: ENDs ------------------");
    }
}
