package rnd.stream.practice1;

import java.util.List;
import java.util.stream.Collectors;

public class StreamPracticeMain2 {

    public static void main(String[] args) {

    }

    /**
     * Exercise-1: Obtain a list of products belongs to category "Books" with price > 100.
     */
    public void exercise1(List<Product> productRepo) {
        List<Product> result = productRepo.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase("Books"))
                .filter(p -> p.getPrice() > 100)
                .collect(Collectors.toList());
    }

    /**
     * Exercise-2: Obtain a list of order with products belong to category "Baby"
     */
    public void exercise2(List<Order> orderRepo) {
        List<Order> result = orderRepo.stream()
                .filter(o -> o.getProducts()
                        .stream()
                        .anyMatch(p -> p.getCategory().equalsIgnoreCase("Baby"))
                )
                .collect(Collectors.toList());
    }

    /**
     * Exercise-3: Obtain a list of product with category="Toys" and then apply 10% discount
     */
    public void exercise3(List<Product> productRepo) {
        /*List<Object> result = productRepo.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase("Toys"))
                .map(p -> p.withPrice(p.getPrice() * 0.9))
                .collect(Collectors.toList());*/
    }

    /**
     * Exercise-4: Obtain a list of products ordered by customer of tier 2 between 01-Feb-2021 and 01-Apr-2021
     */
    public void exercise4() { }

    /**
     * Exercise-5: Get the cheapest products of "Books" category
     */
    public void exercise5() { }

    /**
     * Exercise-6: Get the 3 most recent placed order
     */
    public void exercise6() { }

    /**
     * Exercise-7: Get a list of orders which were ordered on 15-Mar-2021, log the order records to the console and then
     *              return its product list
     */
    public void exercise7() { }

    /**
     * Exercise-8: Calculate total lump sum of all orders placed in Feb-2021
     */
    public void exercise8() { }

    /**
     * Exercise-9: Calculate order average payment placed on 14-Mar-2021
     */
    public void exercise9() { }

    /**
     * Exercise-10: Obtain a collection of statistic figures (i.e. sum,average,max,min,count) for all products of category "Books"
     */
    public void exercise10() { }

    /**
     * Exercise-11: Obtain a data map with order id and order's product count
     */
    public void exercise11() { }

    /**
     * Exercise-12: Produce a data map with order records grouped by customer
     */
    public void exercise12() { }


    /**
     * Exercise-13: Produce a data map with order record and product total sum
     */
    public void exercise13() { }

    /**
     * Exercise-14: Obtain a data map with list of product name by category
     */
    public void exercise14() { }

    /**
     * Exercise-15: Get the most expensive product by category
     */
    public void exercise15() { }

}
