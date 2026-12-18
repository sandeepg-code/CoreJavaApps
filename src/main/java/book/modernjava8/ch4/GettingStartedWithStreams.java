package book.modernjava8.ch4;

import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * 4.2 Getting started with Streams.
 */
public class GettingStartedWithStreams {

    List<Dish> menu = new DishData().getMenuList();

    public static void main(String[] args) {

        GettingStartedWithStreams gettingStartedWithStreams = new GettingStartedWithStreams();
        gettingStartedWithStreams.displayAllMenus();
        gettingStartedWithStreams.getThreeHighCaloricDishNames();
        gettingStartedWithStreams.internalOperationAreLazy();
        gettingStartedWithStreams.getHighCaloricDishCount();
        gettingStartedWithStreams.streamInternalIteration();
    }

    public void getThreeHighCaloricDishNames() {
        System.out.println("-------------------------------- :: getThreeHighCaloricDishNames() :: --------------------------------");
        List<String> threeHighCaloricDishNames =  menu.stream()
                .filter(dish -> dish.getCalories() > 300)
                .map(Dish::getName)
                .limit(3)
                .collect(toList());
        System.out.println(threeHighCaloricDishNames);
    }

    public void internalOperationAreLazy() {
        System.out.println("-------------------------------- :: internalOperationAreLazy() :: --------------------------------");
        List<String> names = menu.stream()
                .filter( dish -> {
                                    System.out.print("filtering: " + dish.getName() + " ==> ");
                                    return dish.getCalories() > 300;
                                })
                .map( dish -> {
                                    System.out.println("mapping: " + dish.getName() );
                                    return dish.getName();
                            })
                .limit(3)
                .collect(toList());
        System.out.println(names);
    }

    public void displayAllMenus() {
        System.out.println("-------------------------------- :: displayAllMenus() :: --------------------------------");
        menu.stream().forEach(System.out::println);
    }

    public void getHighCaloricDishCount() {
        System.out.println("-------------------------------- :: getHighCaloricDishCount() :: --------------------------------");
        long highCaloricCount = menu.stream()
                            .filter(dish -> dish.getCalories() > 300)
                            .distinct()
                            .limit(3)
                            .count();
        System.out.println("High Caloric Dish Count (with limit to 3): " + highCaloricCount);

        long highCaloricCountWithoutLimit = menu.stream()
                .filter(dish -> dish.getCalories() > 300)
                .distinct()
                //.limit(3)
                .count();
        System.out.println("High Caloric Dish Count: " + highCaloricCountWithoutLimit);
    }

    public void streamInternalIteration() {
        System.out.println("-------------------------------- :: streamInternalIteration() :: --------------------------------");
        List<String> dishNames = menu.stream()
                .map(Dish::getName)
                //.forEach(System.out::println);
                .collect(toList());
        System.out.println(dishNames + ", Size: " + dishNames.size());
    }
}
