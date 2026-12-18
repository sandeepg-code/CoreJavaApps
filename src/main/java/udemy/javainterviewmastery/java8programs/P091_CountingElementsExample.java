package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Problem Statement: Real-world Use Case: Group Products by Category using collect (Collectors.groupingBy()) Method
 */
public class P091_CountingElementsExample {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics"),
                new Product("Shirt", "Clothing"),
                new Product("Phone", "Electronics"),
                new Product("Jeans", "Clothing")
        );
        System.out.println(products);

        // Group the products by category
        Map<String, List<Product>> productMap = products.stream()
                .collect(Collectors.groupingBy((p) -> p.getCategory()));
        System.out.println(productMap);

        // Group the products by Category using Method Reference.
        Map<String, List<Product>> productMap2 = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));
        System.out.println(productMap2);
    }
}

class Product {
    private String name;
    private String category;

    public Product(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "[ " + this.name + ", " + this.category + "]";
    }
}
