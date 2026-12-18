package abacus.cumulative;

public class Cumulative_1to100 {

    public static void main(String[] args) {
        Cumulative_1to100 cumulative1to100 = new Cumulative_1to100();
        cumulative1to100.processFirst50();
        cumulative1to100.processSecond50();
    }

    private void processFirst50() {
        System.out.println("------------------ Processing 1 to 50 :: STARTs ------------------");
        long result = 0;
        for (int i=1; i<51; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 1 to 50 :: ENDs ------------------");
    }

    private void processSecond50() {
        System.out.println("------------------ Processing 51 to 100 :: STARTs ------------------");
        long result = 1275;
        for (int i=51; i<101; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 51 to 100 :: ENDs ------------------");
    }
}
