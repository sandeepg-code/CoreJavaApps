package book.modernjava8.ch6;

import book.modernjava8.ch4.Dish;
import book.modernjava8.ch4.DishData;

import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReducingAndSummarizing {
    public static void main(String[] args) {
        ReducingAndSummarizing reducingAndSummarizing = new ReducingAndSummarizing();
        List<Dish> dishes = new DishData().getMenuList();

        reducingAndSummarizing.countDishes(dishes);
        reducingAndSummarizing.findingMinMaxCalorieDish(dishes);
        reducingAndSummarizing.summingDishCalories(dishes);
        reducingAndSummarizing.averagingDishCalories(dishes);
        reducingAndSummarizing.dishIntSummaryStatistics(dishes);
        reducingAndSummarizing.usingJoiningForDish(dishes);
        reducingAndSummarizing.generalSummationUsingReduction(dishes);
    }

    private void countDishes(List<Dish> dishes) {
        System.out.println("--------------- In countDishes() --------------- ");

        Long dishCounts = dishes.stream().collect(Collectors.counting());
        System.out.println("Dish Count using Collectors: " + dishCounts);

        long count = dishes.stream().count();
        System.out.println("Dish Count: " + count);
    }

    private void findingMinMaxCalorieDish(List<Dish> dishes) {
        System.out.println("--------------- In findingMinMaxCalorieDish() --------------- ");
        //System.out.println("All Dishes: " + dishes);
        Comparator<Dish> dishesCaloriesComparator = Comparator.comparingInt(Dish::getCalories);
        Optional<Dish> mostCalorieDish = dishes.stream()
                .collect(Collectors.maxBy(dishesCaloriesComparator));
        System.out.println("Max Calories Dish: " + mostCalorieDish);
        Optional<Dish> minCalorieDish = dishes.stream()
                .collect(Collectors.minBy(dishesCaloriesComparator));
        System.out.println("Min Calories Dish: " + minCalorieDish);
    }

    private void summingDishCalories(List<Dish> dishes) {
        System.out.println("--------------- In summingDishCalories() --------------- ");
        Integer caloriesSum = dishes.stream()
                .collect(Collectors.summingInt(Dish::getCalories));
        System.out.println("Sum of Dish Calories: " + caloriesSum);
    }

    private void averagingDishCalories(List<Dish> dishes) {
        System.out.println("--------------- In averagingDishCalories() --------------- ");
        Double averageDishCalories = dishes.stream()
                .collect(Collectors.averagingInt(Dish::getCalories));
        System.out.println("Average of Dish Calories: " + averageDishCalories);
    }

    /**
     * @param dishes
     * This collector gathers all that information in a class called "IntSummaryStatistics" that provides
     * Convenient getter methods to access the results.
     */
    private void dishIntSummaryStatistics(List<Dish> dishes) {
        System.out.println("--------------- In dishIntSummaryStatistics() --------------- ");
        IntSummaryStatistics dishStatistics = dishes.stream()
                .collect(Collectors.summarizingInt(Dish::getCalories));
        System.out.println("Dish Statistics: " + dishStatistics);
    }

    private void usingJoiningForDish(List<Dish> dishes) {
        System.out.println("--------------- In usingJoiningForDish() --------------- ");
        String dishNamesConcatenate = dishes.stream()
                .map(Dish::getName)
                .collect(Collectors.joining());
        System.out.println("Dish Names Concatenated: " + dishNamesConcatenate);

        dishNamesConcatenate = dishes.stream()
                .map(Dish::getName)
                .collect(Collectors.joining(", "));
        System.out.println("Dish Names Concatenated2: " + dishNamesConcatenate);
    }

    private void generalSummationUsingReduction(List<Dish> dishes) {
        System.out.println("--------------- In generalSummationUsingReduction() --------------- ");
        Integer totalCalories = dishes.stream()
                .collect(Collectors.reducing(0, Dish::getCalories, (i, j) -> i + j));
        System.out.println("Total Calories using reducing: " + totalCalories);

        Integer totalCalories2 = dishes.stream()
                .collect(Collectors.reducing(0, Dish::getCalories, Integer::sum));
        System.out.println("Total Calories using Method Ref: " + totalCalories2);

        Integer totalCalories3 = dishes.stream()
                .map(Dish::getCalories)
                .reduce(Integer::sum)
                .get();
        System.out.println("Total Calories using map(): " + totalCalories3);

        int totalCalories4 = dishes.stream()
                .mapToInt(Dish::getCalories)
                .sum();
        System.out.println("Total Calories using mapToInt(): " + totalCalories4);

        Optional<Dish> mostCalorieDish = dishes.stream()
                .collect(Collectors.reducing((d1, d2) -> d1.getCalories() > d2.getCalories() ? d1 : d2));
        System.out.println("Most Calorie Dish: " + mostCalorieDish.get());
    }
}
