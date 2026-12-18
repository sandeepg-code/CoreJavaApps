package book.modernjava8.ch5;

import java.util.*;
import java.util.stream.Collectors;

public class TraderTransactionApp {

    public static void main(String[] args) {

        Trader raoul = new Trader("Raoul", "Cambridge");
        Trader mario = new Trader("Mario", "Milan");
        Trader alan = new Trader("Alan", "Cambridge");
        Trader brian = new Trader("Brian", "Cambridge");

        List<Transaction> transactions = Arrays.asList(
                new Transaction(brian, 2011, 300),
                new Transaction(raoul, 2012, 1000),
                new Transaction(raoul, 2011, 400),
                new Transaction(mario, 2012, 710),
                new Transaction(mario, 2012, 700),
                new Transaction(alan, 2012, 950)
        );

        TraderTransactionApp traderTransactionApp = new TraderTransactionApp();
        //traderTransactionApp.solution1(transactions);
        //traderTransactionApp.solution2(transactions);
        //traderTransactionApp.solution3(transactions);
        //traderTransactionApp.solution4(transactions);
        //traderTransactionApp.solution5(transactions);
        //traderTransactionApp.solution6(transactions);
        //traderTransactionApp.solution7(transactions);
        traderTransactionApp.solution8(transactions);

    }

    // 1. Finds all transactions in 2011 and sort by value (small to high)
    private void solution1 (List<Transaction> transactions) {
        System.out.println("===== Solution-1. Finds all transactions in 2011 and sort by value (small to high) =====");
        transactions.stream().forEach(System.out::println);
        List <Transaction> tr2011 = transactions.stream()
                                            .filter(transaction -> transaction.getYear() == 2012)
                                            .sorted(Comparator.comparing(Transaction::getValue))
                                            //.sorted(Comparator.comparing(Transaction::getValue).reversed())
                                            .collect(Collectors.toList());
        System.out.println("------ post applying filter() and sorted() -------");
        tr2011.stream().forEach(System.out::println);
    }

    // 2. What are all the unique cities where the traders work?
    private void solution2(List<Transaction> transactions) {
        System.out.println("===== Solution-2. What are all the unique cities where the traders work? =====");
        transactions.stream().map(transaction -> transaction.getTrader().getCity()).forEach(System.out::println);
        List<String> cities = transactions.stream()
                .map(transaction -> transaction.getTrader().getCity())
                .distinct()
                .collect(Collectors.toList());
        System.out.println("------ post applying distinct() -------");
        cities.stream().forEach(System.out::println);

        // Instead of distinct() using set.
        System.out.println("---------- using Set instead of distinct() ----------");
        Set<String> citiesSet = transactions.stream().map(transaction -> transaction.getTrader().getCity())
                .collect(Collectors.toSet());
        cities.stream().forEach(System.out::println);
    }

    // 3. Finds all traders from Cambridge and sort them by name.
    private void solution3(List<Transaction> transactions) {
        System.out.println("===== Solution-3. Finds all traders from Cambridge and sort them by name. =====");
        transactions.stream().forEach(System.out::println);
        System.out.println("---------- after filter() for Cambridge City ----------");
        List<Trader> traders = transactions.stream()
                .map(Transaction::getTrader)
                .filter(trader -> trader.getCity().equals("Cambridge"))
                .distinct()
                .sorted(Comparator.comparing(Trader::getName))
                .collect(Collectors.toList());
        traders.stream().forEach(System.out::println);

    }

    // 4. Returns a string of all traders' names sorted alphabetically
    private void solution4(List<Transaction> transactions) {
        System.out.println("===== Solution-4. Returns a string of all traders' names sorted alphabetically. =====");
        String traderNames = transactions.stream()
                .map(transaction -> transaction.getTrader().getName())
                .distinct()
                .sorted()
                .reduce("", (n1, n2) -> n1 + n2);
        System.out.println(traderNames);

        /**
         * The above solution is inefficient (all Strings are repeatedly concatenated, which creates a new String object at each iteration).
         * More efficient solution that uses joining() as follows - which internally makes use of a StringBuilder.
         */

        String traderNamesUsingJoining = transactions.stream()
                .map(transaction -> transaction.getTrader().getName())
                .distinct()
                .sorted()
                .collect(Collectors.joining());
        System.out.println("Using Collectors.joining()");
        System.out.println(traderNamesUsingJoining);
    }

    // 5. Are any traders based in Milan?
    private void solution5(List<Transaction> transactions) {
        System.out.println("===== Solution-5. Are any traders based in Milan? =====");
        boolean milanBased = transactions.stream()
                .anyMatch(transaction -> transaction.getTrader().getCity().equals("Milan"));
        System.out.println("Are any traders based in Milan ? " + milanBased );
    }

    // 6. Prints all transactions' values from the traders living in Cambridge
    private void solution6(List<Transaction> transactions) {
        System.out.println("===== Solution-6. Prints all transactions' values from the traders living in Cambridge. =====");
        transactions.stream().forEach(System.out::println);
        System.out.println("---------- Post processing solution 6 -------------- ");
        List<Integer> cambridgeTransactionValues = transactions.stream()
                .filter(transaction -> transaction.getTrader().getCity().equals("Cambridge"))
                .map(Transaction::getValue)
                .collect(Collectors.toList());
        cambridgeTransactionValues.stream().forEach(System.out::println);

        System.out.println("------------ Another solution ---------------------");
        transactions.stream()
                .filter(t-> "Cambridge".equals(t.getTrader().getCity()))
                .map(Transaction::getValue)
                .forEach(System.out::println);
    }

    // 7. What's the highest value of all the transactions?
    private void solution7(List<Transaction> transactions) {
        System.out.println("===== Solution-7. What's the highest value of all the transactions? =====");
        transactions.stream().forEach(System.out::println);
        System.out.println("---------- Post processing solution 7 -------------- ");
        Optional<Integer> highestTransactionValue = transactions.stream()
                .map(Transaction::getValue) // Extracts the value of each transaction
                .reduce(Integer::max); // Calculates the max of the resulting stream
        System.out.println(highestTransactionValue);
    }

    // 8. Finds the transaction with the smallest value
    private void solution8(List<Transaction> transactions) {
        System.out.println("===== Solution-8. Finds the transaction with the smallest value. =====");
        transactions.stream().forEach(System.out::println);
        System.out.println("---------- Post processing solution 8 -------------- ");
        Optional<Transaction> smallestTransactionValue = transactions.stream()
                .reduce((t1, t2) -> t1.getValue() < t2.getValue() ? t1 : t2);
        System.out.println(smallestTransactionValue);
        System.out.println(smallestTransactionValue.get());
        System.out.println(smallestTransactionValue.get().getValue());

        /**
         * You can do better.
         * A stream supports the methods min and max that takes a Comparator as argument to specify which key to compare with when calculating the minimum
         * and maximum.
         */
        Optional<Transaction> smallestTransactionValue2 = transactions.stream()
                .min(Comparator.comparing(Transaction::getValue));
        System.out.println("Using min(Comparator.comparing) . . .");
        //System.out.println(smallestTransactionValue2);
        System.out.println(smallestTransactionValue2.get().getValue());
    }
}
