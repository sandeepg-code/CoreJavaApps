package udemy.javaspringboot;

/**
 * Learning Objective: Create amd use a functional interface with lambda expressions to apply different pricing rules.
 */

@FunctionalInterface
interface DiscountStrategy {
    double apply(double price);
}

class PriceCalculator {
    static double calculate(double price, DiscountStrategy strategy) {
        return strategy.apply(price);
    }
}

public class Ex9_ApplyDiscountsWithLambdaExpressions {
    public static void main(String[] args) {
        double originalPrice = 1000.0;

        System.out.println("originalPrice: " + originalPrice);

        // 1. 10% Discount using a lambda expression
        double percentDiscount = PriceCalculator.calculate(originalPrice, price -> price * 0.90);
        System.out.println("10% discount on original price: " + percentDiscount);

        // 2. Flat ₹200 discount using a lambda expression
        double flatDiscount = PriceCalculator.calculate(originalPrice, price -> price - 200);
        System.out.println("Flat ₹200 discount on original price: " + flatDiscount);

        //3. No discount
        double noDiscount = PriceCalculator.calculate(originalPrice, price -> price);
        System.out.println("No discount: " + noDiscount);
    }
}
