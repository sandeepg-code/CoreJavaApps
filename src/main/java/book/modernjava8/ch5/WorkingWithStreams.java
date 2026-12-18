package book.modernjava8.ch5;

import book.modernjava8.ch4.Dish;
import book.modernjava8.ch4.DishData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * This chapter covers:
 *  - Filtering, Slicing, and mapping
 *  - Finding, matching, and reducing
 *  - Using numeric streams (primitive stream specializations)
 *  - Creating streams from multiple sources
 *  - Infinite streams
 */
public class WorkingWithStreams {

    List<Dish> menu = new DishData().getMenuList();
    List<Dish> specialMenu = new SpecialDishData().getSpecialMenuList();

    public static void main(String[] args) {
        WorkingWithStreams workingWithStreams = new WorkingWithStreams();
        // workingWithStreams.internalVsExternalIteration();
        workingWithStreams.filteringUniqueElements();
        // workingWithStreams.streamSlicing();
    }

    public void internalVsExternalIteration() {

        // External Iteration
        List<Dish> vegetarianDishes = new ArrayList<>();
        for (Dish d:menu) {
            if (d.isVegetarian())
                vegetarianDishes.add(d);
        }
        System.out.println("----------------- Using External Iteration -----------------");
        vegetarianDishes.stream().forEach(System.out::println);

        // Internal Iteration
        List<Dish> vegetarianDishes2 = menu.stream()
                .filter(Dish::isVegetarian)
                .collect(toList());
        System.out.println("\n-----------------  Using Internal Iteration -----------------");
        vegetarianDishes.stream().forEach(System.out::println);
    }

    public void filteringUniqueElements() {
        List<Integer> numbers = Arrays.asList(1, 2, 1, 3, 3, 2, 4);
        numbers.stream().forEach(System.out::println);
        System.out.println("------------------- filtering even numbers -------------------");
        numbers.stream()
                .filter(i -> i%2 == 0)
                .distinct()
                .forEach(System.out::println);
    }

    public void streamSlicing() {

        System.out.println("-----------------  List of all Special Menu Dishes -----------------");
        specialMenu.stream().forEach(System.out::println);
        System.out.println("\n-----------------*********** filteredMenu ***********-----------------");
        List<Dish> filteredMenu = specialMenu.stream()
                .filter(dish -> dish.getCalories() < 320)
                .collect(toList());
        filteredMenu.stream().forEach(System.out::println);

        System.out.println("\n-----------------*********** slicedMenu1 :: takeWhile() ***********-----------------");
        List<Dish> slicedMenu1 = specialMenu.stream()
                .takeWhile(dish -> dish.getCalories() < 320)
                .collect(toList());
        slicedMenu1.stream().forEach(System.out::println);

        System.out.println("\n-----------------********** slicedMenu2 :: dropWhile() ************-----------------");
        List<Dish> slicedMenu2 = specialMenu.stream()
                .dropWhile(dish -> dish.getCalories() < 320)
                .collect(toList());
        slicedMenu2.stream().forEach(System.out::println);

    }
}
