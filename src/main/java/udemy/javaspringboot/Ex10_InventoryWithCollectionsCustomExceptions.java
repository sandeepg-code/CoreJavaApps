package udemy.javaspringboot;

/**
 * Learning Objective: Use a Map and a sorted Set to manage data, and signal business errors with a custom checked exception.
 */

import java.util.*;
import java.util.stream.Collectors;

class OutOfStockException extends Exception {
    OutOfStockException(String message) {
        super(message);
    }
}

class Inventory {

    private final Map<String, Integer> stock = new HashMap<>();

    void add(String item, int quantity) {
        // TODO
        if (quantity <= 0)
            throw new IllegalArgumentException("quantity is either zero or negative");
        /*int currentQuantity = 0;
        if (stock.containsKey(item))
            currentQuantity = stock.get(item);
        stock.put(item,currentQuantity+quantity);*/
        stock.merge(item, quantity, Integer::sum);
    }

    int quantityOf(String item) {
        // TODO
        /*if (stock.containsKey(item))
            return stock.get(item);*/
        return stock.getOrDefault(item,0);
    }

    void remove(String item, int quantity) throws OutOfStockException {
        // TODO
        int currentQuantity = quantityOf(item); //stock.get(item);
        if (currentQuantity < 1)
            throw new OutOfStockException("Not enough stock");
        stock.put(item,currentQuantity - quantity);
    }

    Set<String> itemsInStock() {
        // TODO
        /*TreeSet<String> items = stock.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 0)
                .map(Map.Entry::getKey)
                //.sorted()
                //.collect(Collectors.toSet());
                .collect(Collectors.toCollection(TreeSet::new));*/
        Set<String> items = new TreeSet<>();
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            if (entry.getValue() > 0) {
                items.add(entry.getKey());
            }
        }
        return items;
    }
}

public class Ex10_InventoryWithCollectionsCustomExceptions {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.add("shoes", 2);
        inv.add("glass", 5);
        inv.add("ball",8);

        System.out.println("Shoes quantity: " + inv.quantityOf("shoes"));
        System.out.println("glass quantity: " + inv.quantityOf("glass"));
        System.out.println("ball quantity: " + inv.quantityOf("ball"));

        System.out.println(inv.itemsInStock());
        try {
            System.out.println("removing some glasses");
            inv.remove("glass",5);
        } catch (OutOfStockException e) {
            throw new RuntimeException(e);
        }

        System.out.println(inv.itemsInStock());
        /*try {
            System.out.println("removing some glasses");
            inv.remove("glass",1);
        } catch (OutOfStockException e) {
            throw new RuntimeException(e);
        }*/

    }
}
