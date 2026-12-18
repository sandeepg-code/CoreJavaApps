package interviewprep.javaconcept;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Java8CodingProblems {
    public static void main(String[] args) {
        //separateOddEvenNumbers();
        //removeDupListElements();
        //characterFrequencyInString();
        //elementFrequencyInArray();
        //decimalListReversed();
        //joinStringsList();
        //multiplesOfFive();
        //maximumAndMinimumFromList();
        //mergeTwoUnsortedToOneSortedArray();
        //mergeTwoUnsortedArrayToSingleArrayWithoutDuplicate();
        //threeMaxMinNumberFromList();
        //anagramString();
        //sumOfAllDigitsOfNumber();
        secondLargestNumberInIntArray();
    }

    // 1. Separate Odd and Even Numbers
    public static void separateOddEvenNumbers() {
        System.out.println("In separateOddEvenNumbers() . . . ");
        List<Integer> numList = Arrays.asList(22,25,41,71,18,67,54,82,91,5,63,95,57,89);
        Map<Boolean, List<Integer>> oddEvenPartition = numList.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println(oddEvenPartition);
        Set<Map.Entry<Boolean, List<Integer>>> entries = oddEvenPartition.entrySet();
        for (Map.Entry<Boolean, List<Integer>> entry: entries) {
            System.out.println("---------");
            if (entry.getKey())
                System.out.println("Even");
            else
                System.out.println("Odd");
            System.out.println("---------");
            List<Integer> valueList = entry.getValue();
            for (int i:valueList)
                System.out.println(i);

        }
    }

    // 2. Remove Duplicate Elements From List
    public static void removeDupListElements() {
        System.out.println("In removeDupListElements() . . . ");
        List<String> strList = Arrays.asList("Java", "Cobol", "Pascal", "Mainframe", "C#", "Pascal", "Ruby", "Python", "Java");
        System.out.println(strList);
        List<String> distinctStrList = strList.stream().distinct().collect(Collectors.toList());
        System.out.println(distinctStrList);
    }

    // 3. Frequency of Each Character In String
    public static void characterFrequencyInString() {
        System.out.println("In characterFrequencyInString() . . . ");
        String str = "Java Pages from Oracle jdk documentation";
        System.out.println(str);
        Map<Integer, Long> charCount = str.chars()
                .mapToObj(c -> c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(charCount);
    }

    // 4. Frequency of Each Element In An Array
    public static void elementFrequencyInArray() {
        System.out.println("In elementFrequencyInArray() . . . ");
        List<String> stationaryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
        System.out.println(stationaryList);
        Map<String, Long> stationaryCountMap = stationaryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(stationaryCountMap);
    }

    // 5. Sort The List In Reverse Order
    public static void decimalListReversed() {
        System.out.println("In decimalListReversed() . . . ");
        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 58.98, 21.12);
        System.out.println(decimalList);
        //decimalList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        List<Double> reveredSortedDecimalList = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(reveredSortedDecimalList);
        List<Double> sortedDecimalList = decimalList.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedDecimalList);
    }

    // 6. Join List Of Strings With Prefix, Suffix And Delimiter
    public static void joinStringsList() {
        System.out.println("In joinStringsList() . . . ");
        List<String> strList = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");
        System.out.println(strList);
        String joinedStrList = strList.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joinedStrList);
        String joinedStrList2 = strList.stream().collect(Collectors.joining("|", "{", "}"));
        System.out.println(joinedStrList2);
    }

    // 7. Print Multiples Of 5 From the list
    public static void multiplesOfFive() {
        System.out.println("In multiplesOfFive() . . . ");
        List<Integer> listOfIntegers = Arrays.asList(45,12,56,15,24,75,31,89);
        System.out.println(listOfIntegers);
        listOfIntegers.stream().filter(i -> i % 5 == 0).forEach(System.out::println);
    }

    // 8. Maximum & Minimum In A List
    public static void maximumAndMinimumFromList() {
        System.out.println("In maximumAndMinimumFromList() . . . ");
        List<Integer> listOfIntegers = Arrays.asList(45,12,56,15,24,75,31,89);
        System.out.println(listOfIntegers);
        Integer max = listOfIntegers.stream().max(Comparator.naturalOrder()).get();
        System.out.println("Max: " + max);
        Integer min = listOfIntegers.stream().min(Comparator.naturalOrder()).get();
        System.out.println("Min: " + min);
    }

    // 9. Merge Two Unsorted Arrays Into Single Sorted Array
    public static void mergeTwoUnsortedToOneSortedArray() {
        System.out.println("In mergeTwoUnsortedToOneSortedArray() . . . ");
        int[] a = new int[] {4,2,7,1};
        System.out.println("a: " + Arrays.toString(a));
        int[] b = new int[] {8,3,9,5};
        System.out.println("b: " + Arrays.toString(b));

        int[] mergedAndSortedArr = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
        System.out.println("Sorted: " + Arrays.toString(mergedAndSortedArr));
    }

    // 10. Anagram Program In Java 8
    public static void anagramString() {
        System.out.println("In anagramString() . . . ");
        String s1 = "RaceCar";
        String s2 = "CarRace";
        System.out.println(s1 + " ---- " + s2);

        s1 = Stream.of(s1.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
        s2 = Stream.of(s2.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
        System.out.println(s1 + " ---- " + s2);

        if (s1.equals(s2))
            System.out.println("Two strings are anagram");
        else
            System.out.println("Two strings are not anagram");

    }

    // 11. Merge Two Unsorted Arrays Into Single Sorted Array Without Duplicates
    public static void mergeTwoUnsortedArrayToSingleArrayWithoutDuplicate() {
        System.out.println("In mergeTwoUnsortedArrayToSingleArrayWithoutDuplicate() . . . ");
        int[] a = new int[] {4,2,5,1};
        System.out.println("a: " + Arrays.toString(a));
        int[] b = new int[] {8,1,9,5};
        System.out.println("b: " + Arrays.toString(b));

        int[] distinctSortedArr = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().distinct().toArray();
        System.out.println("Distinct Sorted: " + Arrays.toString(distinctSortedArr));
    }

    // 12. Sum of all Digits of a Number
    public static void sumOfAllDigitsOfNumber() {
        System.out.println("In sumOfAllDigitsOfNumber() . . . ");
        int i = 15623;
        Integer sumOfDigits = Stream.of(String.valueOf(i).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println("sumOfDigits: " + i + " is " + sumOfDigits);
    }

    // 13. Three Max & Min Numbers From the List
    public static void threeMaxMinNumberFromList() {
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        System.out.println("In threeMaxMinNumberFromList() . . . " + listOfIntegers);

        System.out.println("----------------------");
        System.out.println("Minimum 3 numbers");
        System.out.println("----------------------");
        listOfIntegers.stream().sorted().limit(3).forEach(System.out::println);

        System.out.println("----------------------");
        System.out.println("Maximum 3 numbers");
        System.out.println("----------------------");
        listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
    }


    // 14. Second-Largest Number In An Integer Array
    public static void secondLargestNumberInIntArray() {
        System.out.println("In secondLargestNumberInIntArray() . . . ");
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        System.out.println(listOfIntegers);
        List<Integer> sortedNumbers = listOfIntegers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("sortedNumbers: " + sortedNumbers);
        Integer secondLargestNumber = listOfIntegers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("secondLargestNumber: " + secondLargestNumber);
    }

    // 15. Sort List Of String In Increasing Order Of Their Length

    // 16. Common Elements Between Two Arrays

    // 17. Sum & Average Of all Elements Of an array

    // 18. Reverse Each word Of a String

    // 19. Reverse An Integer Array

    // 20. Find Strings Which Start With Number

    // 21. Palindrome Program In Java 8

    // 22. Find Duplicate Elements From An Array

    // 23. Last Element of An Array

    // 24. Fibonacci Series

    // 25. Age of Person In Years

}
