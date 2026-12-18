package udemy.javaspringboot;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;


/**
 * Calculate Shopping Cart Totals with BigDecimal
 *
 * Learning Objective: Use "BigDecimal" for precise monetary calculations, including quantity totals, discounts, and final payable amounts.
 */
class CartItem {
    String name;
    BigDecimal price;
    int quantity;

    CartItem(String name, BigDecimal price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    BigDecimal totalPrice() {
        if (price == null || quantity <= 0)
            return BigDecimal.ZERO;
        return this.price.multiply(BigDecimal.valueOf(this.quantity));
    }
}

class CartCalculator {

    static BigDecimal subtotal(List<CartItem> items) {
        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item:items)
            total = total.add(item.totalPrice());
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    static BigDecimal applyDiscount(
            BigDecimal subtotal,
            BigDecimal discountPercent
    ) {
        BigDecimal discount = subtotal
                .multiply(discountPercent)
                .divide(BigDecimal.valueOf(100));

        return subtotal
                .subtract(discount)
                .setScale(2, RoundingMode.HALF_UP);
    }
}

public class Ex15_CalculateShoppingCartTotals {
    public static void main(String[] args) {
        CartItem cartItem = new CartItem("Mouse", new BigDecimal(5.25), 3);
        System.out.println(cartItem.totalPrice());

        List<CartItem> cart = List.of(
                new CartItem("Notebook", new BigDecimal("2.99"), 3), // Total: 8.97
                new CartItem("Pen", new BigDecimal("1.50"), 2)        // Total: 3.00
        );
        System.out.println("Subtotal: " + CartCalculator.subtotal(cart));
        // Expected Output: 11.97

        // 2. Test with empty cart
        System.out.println("Empty Subtotal: " + CartCalculator.subtotal(List.of()));
        // Expected Output: 0.00
    }
}
