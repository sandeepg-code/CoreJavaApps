package abacus.fundamentals;

import java.text.DecimalFormat;

public class Fundamental_09April2022 {
    private DecimalFormat decimalFormat = new DecimalFormat("#.00");

    public static void main(String[] args) {
        // Fundamental plus of: 2441, 4577, 6688, 9455, 8866
        double num = 8866;
        new Fundamental_10March2022().generateFundamentalOfNum(num);
    }

    public void generateFundamentalOfNum(double num) {
        double result = num;
        System.out.println("Fundamental of " + num + " plus 25 steps.");
        for (int i=1; i<=25; i++) {
            System.out.println("Step "+i+" = " + decimalFormat.format(result));
            result += num;
        }
    }
}
