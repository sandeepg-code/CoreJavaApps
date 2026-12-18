package abacus.fundamentals;

import java.text.DecimalFormat;

public class Fundamental_17March2022 {

    private DecimalFormat decimalFormat = new DecimalFormat("#.00");

    public static void main(String[] args) {
        // Fundamental plus of: 36.5, 48.2, 76.6, 59.4, 44.4
        double num = 44.4;
        new Fundamental_10March2022().generateFundamentalOfNum(num);
    }

    public void generateFundamentalOfNum(double num) {
        double result = num;
        System.out.println("Fundamental of " + num + " plus 25 steps.");
        for (int i=1; i<=25; i++) {
            System.out.println("Step "+i+" = " + decimalFormat.format(result));
            result = result + num;
        }
    }
}
