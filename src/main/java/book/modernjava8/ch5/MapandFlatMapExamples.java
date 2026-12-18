package book.modernjava8.ch5;

import book.modernjava8.ch4.Dish;
import book.modernjava8.ch4.DishData;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class MapandFlatMapExamples {

    List<String> words = Arrays.asList("Modern","Java","In","Action");
    List<Dish> menu = new DishData().getMenuList();

    public static void main(String[] args) {
        MapandFlatMapExamples mObj = new MapandFlatMapExamples();
        mObj.processStringUsingMap();
        mObj.processDishNames();
        mObj.processArraysOfStream();
        mObj.usingArraysOfStreamForWords();
        mObj.quizOneNumberSquare();
        mObj.quizTwoPairTwoListNumbers();
    }

    public void processStringUsingMap() {
        List<Integer> wordLengths = words.stream()
                .map(String::length)
                .collect(toList());
        System.out.println(words + " :: " + wordLengths);
    }

    public void processDishNames() {
        List<String> dishNames = menu.stream()
                .map(Dish::getName)
                .collect(toList());
        System.out.println("Dish Names: " + dishNames);
        List<Integer> dishNameLength = menu.stream()
                .map(Dish::getName)
                .map(String::length)
                .collect(toList());
        System.out.println("Dish Names Length: " + dishNameLength);
    }

    public void processArraysOfStream() {
        String[] arraysOfWords = {"GoodBye","World"};
        Stream<String> stringStream = Arrays.stream(arraysOfWords);
        System.out.println(stringStream.collect(toList()));
    }

    public void usingArraysOfStreamForWords() {
        List<Stream<String>> streamList = words.stream()
                .map(word -> word.split(""))
                .map(Arrays::stream)
                .collect(toList());
        System.out.println(streamList);

        List<String> wordLists = words.stream()
                .map(w -> w.split(""))
                .flatMap(Arrays::stream)
                .distinct()
                .collect(toList());
        System.out.println(wordLists);
    }

    public void quizOneNumberSquare() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(toList());
        System.out.println("Quiz-1: " + numbers + " Number Squares:: " + squares);
    }

    public void quizTwoPairTwoListNumbers() {
        List<Integer> numbers1 = Arrays.asList(1, 2, 3);
        List<Integer> numbers2 = Arrays.asList(3, 4);
        List<int[]> pairs = numbers1.stream()
                .flatMap(i -> numbers2.stream().map(j -> new int[]{i, j}))
                .collect(toList());
        System.out.println("Quiz-2: Number pairs :: " + pairs);
        for (int i=0; i<pairs.size();i++) {
            System.out.println(Arrays.toString(pairs.get(i)));
        }
    }
}
