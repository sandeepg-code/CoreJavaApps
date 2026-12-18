package udemy.javaspringboot;

/**
 * Validate an Order with Custom Exceptions
 *
 * Learning Objective:
 */

class InvalidOrderException extends Exception {

    InvalidOrderException(String message) {
        super(message);
    }
}

class OrderService {

    static double placeOrder(String productName, int quantity, double price)
            throws InvalidOrderException {

        // TODO: validate productName
        if (productName == null || productName.isBlank() || productName.isEmpty())
            throw new InvalidOrderException("Product name is required");

        // TODO: validate quantity
        if (quantity <= 0)
            throw new InvalidOrderException("Quantity must be greater than zero");

        // TODO: validate price
        if (price <=0 )
            throw new InvalidOrderException("Price must be greater than zero");

        return quantity * price; // TODO: calculate and return total
    }
}

public class Ex12_ValidateOrderCustomException {
    public static void main(String[] args) {
        try {
            System.out.println( OrderService.placeOrder("Keyboard", 2, 1500) );
        } catch (InvalidOrderException e) {
            throw new RuntimeException(e);
        }

    }

}
