package abacus.fundamentals;

import java.text.DecimalFormat;

public class Fundamental_3March2022 {

    private DecimalFormat decimalFormat = new DecimalFormat("#.00");

    public static void main(String[] args) {

        //new Fundamental_3March2022().fundamental88_02();

        // 88.02, 45.36, 67.21, 44.08, 65.22
        double num = 65.22;
        new Fundamental_3March2022().genericFundamentalCalculation(num);

    }

    public void fundamental88_02() {
        // Fundamental of 88.02 with plus 25 steps.
        double num = 88.02;
        double result = num;

        for (int i=1; i<=25; i++) {
            System.out.println("Step "+i+" = " + decimalFormat.format(result));
            result = result + num;
        }
    }

    public void genericFundamentalCalculation(double num) {
        double result = num;
        System.out.println("Fundamental of " + num + " plus 25 steps.");
        for (int i=1; i<=25; i++) {
            System.out.println("Step "+i+" = " + decimalFormat.format(result));
            result = result + num;
        }
    }
}
