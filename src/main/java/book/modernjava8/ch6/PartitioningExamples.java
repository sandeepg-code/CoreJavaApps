package book.modernjava8.ch6;

import book.modernjava8.ch4.Dish;
import book.modernjava8.ch4.DishData;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;

import static java.util.Comparator.comparingInt;
import static java.util.stream.Collectors.*;

/**
 * 6.4 Partitioning
 *      Partitioning is a special case of grouping: having a predicate called a partitioning function as a classification function.
 */
public class PartitioningExamples {

    public static void main(String[] args) {
        PartitioningExamples partObj = new PartitioningExamples();
        List<Dish> dishes = new DishData().getMenuList();

        partObj.simplePartitionedMenu(dishes);
        partObj.partitionWithGroupingBy(dishes);
        partObj.usingPartitioningBy(dishes);

        int num = 7;
        partObj.partitionPrimes(num);
        partObj.partitionPrimeUsingPrimeNumbersCollector(num);
    }

    private void simplePartitionedMenu(List<Dish> dishes) {
        System.out.println("\n--------------- In groupDishByType() --------------- ");
        Map<Boolean, List<Dish>> partitionedMenu = dishes.stream()
                .collect(partitioningBy(Dish::isVegetarian));
        System.out.println("Partitioned Menu: "+partitionedMenu);

        List<Dish> vegetarianDishes = partitionedMenu.get(true);
        System.out.println("Veg Dishes: "+vegetarianDishes);
        System.out.println("Non-Veg Dishes: " + partitionedMenu.get(false));

        List<Dish> vegetarianDishes2 = dishes.stream()
                .filter(Dish::isVegetarian)
                .collect(toList());
        System.out.println("Veg Dishes using filters: " + vegetarianDishes2);
    }

    private void partitionWithGroupingBy(List<Dish> dishes) {
        System.out.println("\n--------------- In partitionWithGroupingBy() --------------- ");
        Map<Boolean, Map<Dish.Type, List<Dish>>> vegDishes = dishes.stream()
                .collect(partitioningBy(Dish::isVegetarian,
                        groupingBy(Dish::getType)));
        System.out.println("Veg Dishes partitionBy and groupBy Type: " + vegDishes);

        Map<Boolean, Dish> caloricPartitionedDishes = dishes.stream()
                .collect(partitioningBy(Dish::isVegetarian,
                        collectingAndThen(maxBy(comparingInt(Dish::getCalories)),
                                Optional::get)));
        System.out.println("Caloric Partitioned Dishes: " + caloricPartitionedDishes);
    }

    private void usingPartitioningBy(List<Dish> dishes) {
        System.out.println("\n--------------- In usingPartitioningBy() --------------- ");
        Map<Boolean, Map<Boolean, List<Dish>>> partitionedByCalories = dishes.stream()
                .collect(partitioningBy(Dish::isVegetarian,
                        partitioningBy(d -> d.getCalories() > 500)));
        System.out.println("Partitioned By Calories: " + partitionedByCalories);

        Map<Boolean, Long> partitionedWithCount = dishes.stream()
                .collect(partitioningBy(Dish::isVegetarian, counting()));
        System.out.println("Partitioned With Count: " + partitionedWithCount);
    }

    protected void partitionPrimes(int n) {
        //System.out.println("\n--------------- In partitionPrimes() --------------- ");
       // System.out.println("Check Primes till: " + n);

        Map<Boolean, List<Integer>> collectionOfPrimes = IntStream.rangeClosed(2, n)
                .boxed()
                .collect(partitioningBy(candidate -> isPrime(candidate)));
        //System.out.println("Collections of Prime Partition: " + collectionOfPrimes);

        List<Integer> numbers = IntStream.rangeClosed(2, n).boxed().collect(toList());
        Map<Boolean, List<Integer>> collectionOfPrimes2 = numbers.stream()
                .collect(partitioningBy(candidate -> isPrime2(numbers, candidate)));
        //System.out.println("Prime Collection2: " + collectionOfPrimes2);

    }

    private boolean isPrime(int candidate) {
        boolean isCandidatePrime = false;

        // Method 1.
        /*isCandidatePrime = IntStream.range(2,candidate)
                .noneMatch(i->candidate%i==0);*/

        // Method 2. Optimized using Square Root of candidate.
        int candidateRoot = (int) Math.sqrt( (double) candidate);
        isCandidatePrime = IntStream.rangeClosed(2,candidateRoot)
                .noneMatch(i->candidate%i==0);

        //System.out.println(candidate + " is prime? " + isCandidatePrime );
        return isCandidatePrime;
    }

    private boolean isPrime2(List<Integer> primes, int candidate) {
        boolean isCandidatePrime = false;

        // Method 1.
        /*isCandidatePrime = primes.stream().noneMatch(i -> candidate % i == 0);*/

        // Method 2.
        int candidateRoot = (int) Math.sqrt( (double) candidate);
        isCandidatePrime = primes.stream()
                .takeWhile(i -> i <= candidateRoot)
                .noneMatch(i -> candidate % i == 0);

        return isCandidatePrime;
    }

    protected void partitionPrimeUsingPrimeNumbersCollector(int n) {
        //System.out.println("\n--------------- In partitionPrimeUsingPrimeNumbersCollector() --------------- ");
        //Map<Boolean, List<Integer>> booleanListMap = new PrimeNumbersCollector().partitionPrimesWithCustomCollector(n);
        Map<Boolean, List<Integer>> booleanListMap = new PrimeNumbersCollector().partitionPrimesWithCustomCollectorOptimized(n);
        //System.out.println("Partition Prime with Custom Collector: " + booleanListMap);
    }
}
