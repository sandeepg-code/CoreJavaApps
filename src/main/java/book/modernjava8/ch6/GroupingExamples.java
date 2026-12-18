package book.modernjava8.ch6;

import book.modernjava8.ch4.Dish;
import book.modernjava8.ch4.DishData;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Comparator.comparingInt;
import static java.util.stream.Collectors.*;

public class GroupingExamples {
    public static void main(String[] args) {
        GroupingExamples grpObj = new GroupingExamples();
        List<Dish> dishes = new DishData().getMenuList();

        grpObj.groupDishByType(dishes);
        grpObj.groupDishByCalorieLevel(dishes);
        grpObj.manipulateGroupedElements(dishes);
        grpObj.overloadsGroupingBy(dishes);
        grpObj.groupingByWithMapping(dishes);
        grpObj.groupingByWithFlatmap(dishes);
        grpObj.multilevelGrouping(dishes);
        grpObj.collectingDataInSubgroups(dishes);
        grpObj.mostCaloricDishByType(dishes);
        grpObj.adaptingCollectorResultToDifferentType(dishes);
    }

    private void groupDishByType(List<Dish> dishes) {
        System.out.println("\n--------------- In groupDishByType() --------------- ");
        Map<Dish.Type, List<Dish>> dishesByType = dishes.stream()
                .collect(groupingBy(Dish::getType));
        System.out.println("Dish group by Type:\n" + dishesByType);
    }

    public enum CaloricLevel { DIET, NORMAL, FAT}

    private void groupDishByCalorieLevel(List<Dish> dishes) {
        System.out.println("\n--------------- In groupDishByCalorieLevel() --------------- ");
        Map<CaloricLevel, List<Dish>> dishByCalorieLevel = dishes.stream()
                .collect(groupingBy(
                        dish -> {
                            if (dish.getCalories() <= 400)
                                return CaloricLevel.DIET;
                            else if (dish.getCalories() <= 700)
                                return CaloricLevel.NORMAL;
                            else
                                return CaloricLevel.FAT;
                        }
                ));
        System.out.println("Dish groupBy CalorieLevel:\n"+dishByCalorieLevel);
    }

    private void manipulateGroupedElements(List<Dish> dishes) {
        System.out.println("\n--------------- In manipulateGroupedElements() --------------- ");
        Map<Dish.Type, List<Dish>> dishesGroupByType = dishes.stream()
                .filter(dish -> dish.getCalories() > 500)
                .collect(groupingBy(Dish::getType));
        System.out.println("Dish Calories > 500 and groupBy Type:\n"+dishesGroupByType);
    }

    /**
     * This method helps get all the KEYs irrespective of filter.
     * @param dishes
     */
    private void overloadsGroupingBy(List<Dish> dishes) {
        System.out.println("\n--------------- In overloadsGroupingBy() --------------- ");
        Map<Dish.Type, List<Dish>> dishesGroupByTypeAndFiltering = dishes.stream()
                .collect(groupingBy(Dish::getType,
                                Collectors.filtering(dish -> dish.getCalories() > 500,
                                        Collectors.toList())));
        System.out.println("Dish groupingBy And Filtering:\n"+dishesGroupByTypeAndFiltering);
    }

    private void groupingByWithMapping(List<Dish> dishes) {
        System.out.println("\n--------------- In overloadsGroupingBy() --------------- ");
        Map<Dish.Type, List<Integer>> dishesGroupingByAndMapping = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        Collectors.mapping(Dish::getCalories,
                                Collectors.toList())));
        System.out.println("Dishes GroupingBy and Mapping:\n"+dishesGroupingByAndMapping);
    }

    private void groupingByWithFlatmap(List<Dish> dishes) {
        System.out.println("\n--------------- In groupingByWithFlatmap() --------------- ");
        Map<String, List<String>> dishTags = DishTags.getDishTags();
        Map<Dish.Type, Set<String>> dishesWithTags = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        flatMapping(dish -> dishTags.get(dish.getName())
                                .stream(), toSet())));
        System.out.println("DishTags: \n" + dishesWithTags);
    }

    private void multilevelGrouping(List<Dish> dishes) {
        System.out.println("\n--------------- In multilevelGrouping() --------------- ");
        Map<Dish.Type, Map<CaloricLevel, List<Dish>>> dishesByTypeAndByCalories = dishes.stream().collect(groupingBy(Dish::getType,
                groupingBy(
                        dish -> {
                            if (dish.getCalories() <= 400) return CaloricLevel.DIET;
                            else if (dish.getCalories() <= 700) return CaloricLevel.NORMAL;
                            else return CaloricLevel.FAT;
                        }
                )));
        System.out.println("Dishes first groupingBy Type and then groupingBy Calories:\n"+dishesByTypeAndByCalories);
    }

    private void collectingDataInSubgroups(List<Dish> dishes) {
        System.out.println("\n--------------- In collectingDataInSubgroups() --------------- ");
        Map<Dish.Type, Long> dishesByTypeAndCount = dishes.stream().collect(groupingBy(Dish::getType, counting()));
        System.out.println("Dishes with Type and its count:\n" + dishesByTypeAndCount);
    }


    private void mostCaloricDishByType(List<Dish> dishes) {
        System.out.println("\n--------------- In mostCaloricDishByType() --------------- ");
        Map<Dish.Type, Optional<Dish>> mostCaloricDishes = dishes.stream()
                .collect(groupingBy(Dish::getType, maxBy(comparingInt(Dish::getCalories))));
        System.out.println("Dish byType and byMax Caloric:\n"+mostCaloricDishes);
    }

    private void adaptingCollectorResultToDifferentType(List<Dish> dishes) {
        System.out.println("\n--------------- In mostCaloricDishByType() --------------- ");
        Map<Dish.Type, Dish> collectDishUsingCollectingAndThen = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        collectingAndThen(maxBy(comparingInt(Dish::getCalories)), Optional::get)));
        System.out.println("Dish with 2 collector methods:\n"+collectDishUsingCollectingAndThen);

        Map<Dish.Type, Integer> collectUsingConjunction = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        summingInt(Dish::getCalories)));
        System.out.println("Dish Calories Sum byType:\n"+collectUsingConjunction);

        Map<Dish.Type, Set<CaloricLevel>> dishCaloriesByType = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        mapping(dish -> {
                            if (dish.getCalories() <= 400) return CaloricLevel.DIET;
                            else if (dish.getCalories() <= 700) return CaloricLevel.NORMAL;
                            else return CaloricLevel.FAT;
                        }, toSet()))); // This toSet() doesn't guarantee which type of Set will be returned.
        System.out.println("Dish Caloric Level by DishType:\n"+dishCaloriesByType);

        Map<Dish.Type, HashSet<CaloricLevel>> caloriecLevelByType = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        mapping(dish -> {
                            if (dish.getCalories() <= 400) return CaloricLevel.DIET;
                            else if (dish.getCalories() <= 700) return CaloricLevel.NORMAL;
                            else return CaloricLevel.FAT;
                        }, toCollection(HashSet::new)))); // Here, using the toCollection() you have more control of the type of Set -- Like HashSet.
        System.out.println("Dish CaloricLevel by DishType using toCollection(HashSet::new):\n"+caloriecLevelByType);

        Map<Dish.Type, TreeSet<CaloricLevel>> caloriecLevelByTypeUsingTreeSet = dishes.stream()
                .collect(groupingBy(Dish::getType,
                        mapping(dish -> {
                            if (dish.getCalories() <= 400) return CaloricLevel.DIET;
                            else if (dish.getCalories() <= 700) return CaloricLevel.NORMAL;
                            else return CaloricLevel.FAT;
                        }, toCollection(TreeSet::new)))); // Here, using the toCollection() you have more control of the type of Set -- Like TreeSet.
        System.out.println("Dish CaloricLevel by DishType using toCollection(TreeSet::new):\n"+caloriecLevelByTypeUsingTreeSet);
    }

}


