package abacus.cumulative;

public class Cumulative_301to400 {
    public static void main(String[] args) {
        Cumulative_301to400 cumulative_301to400 = new Cumulative_301to400();
        cumulative_301to400.processFirst50();
        cumulative_301to400.processSecond50();
    }

    private void processFirst50() {
        System.out.println("------------------ Processing 301 to 350 :: STARTs ------------------");
        long result = 45150;
        for (int i=301; i<351; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 301 to 350 :: ENDs ------------------");
    }

    private void processSecond50() {
        System.out.println("------------------ Processing 351 to 400 :: STARTs ------------------");
        long result = 61425;
        for (int i=351; i<401; i++) {
            result = result + i;
            System.out.println(i + " = " + result);
            if (i%10 == 0)
                System.out.println();
        }
        System.out.println("------------------ Processing 351 to 400 :: ENDs ------------------");
    }
}
