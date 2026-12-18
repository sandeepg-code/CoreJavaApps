package udemy.javaspringboot;

/**
 * Learning Objective: Sort Java  objects using "Comparator" by a single field and by multiple fields with custom ordering rules.
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Product {
    String name;
    double price;
    double rating;

    Product(String name, double price, double rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "[" + name + ", " + price + ", " + rating + "]";
    }
}

class ProductSorter {

    static List<Product> sortByPriceAscending(List<Product> products) {
        List<Product> result = new ArrayList<>(products);

        // TODO: sort by price from lowest to highest
        result = products
                .stream()
                .sorted(Comparator.comparingDouble(value -> value.price))
                .toList();
        return result;
    }

    static List<Product> sortByRatingDescending(List<Product> products) {
        List<Product> result = new ArrayList<>(products);

        // TODO: sort by rating from highest to lowest
        result = products
                .stream()
                .sorted(Comparator.comparingDouble((Product prod) -> prod.rating).reversed())
                .toList();

        return result;
    }

    static List<Product> sortByPriceThenName(List<Product> products) {
        List<Product> result = new ArrayList<>(products);

        // TODO:
        // sort by price ascending
        // when prices are equal, sort by name alphabetically
        result = products
                .stream()
                .sorted(Comparator.comparingDouble((Product p) -> p.price)
                        .thenComparing(product -> product.name))
                .toList();

        return result;
    }
}

public class Ex13_SortProductsWithComparators {
    public static void main(String[] args) {

        List<Product> products = List.of(
                new Product("Laptop", 1200.00, 4.5),
                new Product("Mouse", 25.50, 4.2),
                new Product("Keyboard", 75.00, 4.6),
                new Product("Monitor", 300.00, 4.4),
                new Product("Headphone", 75.00, 4.3)
        );

        System.out.println(ProductSorter.sortByPriceAscending(products));
        System.out.println(ProductSorter.sortByRatingDescending(products));
        System.out.println(ProductSorter.sortByPriceThenName(products));
    }
}
