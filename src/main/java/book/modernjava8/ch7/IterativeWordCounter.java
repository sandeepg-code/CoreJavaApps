package book.modernjava8.ch7;

import java.util.Spliterator;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class IterativeWordCounter {

    public static void main(String[] args) {

        IterativeWordCounter itrWordCntObj = new IterativeWordCounter();

        final String SENTENCE = " Nel mezzo del cammin di nostra vita " +
                        "mi ritrovai in una selva oscura" +
                        " ché la dritta via era smarrita ";

        System.out.println("Found " + itrWordCntObj.countWordsIteratively(SENTENCE) + " words");

        itrWordCntObj.processWordCounter(SENTENCE);
        itrWordCntObj.processWordCounterInParallel(SENTENCE);
        itrWordCntObj.processWordUsingSpliterator(SENTENCE);
    }

    public int countWordsIteratively(String s) {
        int counter = 0;
        boolean lastSpace = true;

        for (char c : s.toCharArray()) {
            if (Character.isWhitespace(c)) {
                lastSpace = true;
            } else {
                if (lastSpace)
                    counter++;
                lastSpace = false;
            }
        }

        return counter;
    }

    private int countWords(Stream<Character> stream) {
        WordCounter wordCounter = stream.reduce(new WordCounter(0,true),
                                                WordCounter::accumulate,
                                                WordCounter::combine);
        return wordCounter.getCounter();
    }

    private void processWordCounter(String SENTENCE) {
        System.out.println("Processing using the WordCounter . . . ");
        Stream<Character> stream = IntStream.range(0, SENTENCE.length())
                .mapToObj(SENTENCE::charAt);
        System.out.println("Found " + countWords(stream) + " words.");

    }

    /**
     *
     * @param SENTENCE
     *
     * This method return wrong result.
     *
     * Because the original String is split at arbitrary positions, sometimes a word is divided in two and then counted twice.
     * In general, this demonstrates that going from a sequential stream to a parallel one can lead to a wrong result, if this
     * result may be affected by the position where the stream is split.
     *
     * The Solution consists of ensuring that the String isn't split at a random position but only at the end of a word.
     * SO, implement a Spliterator of Character that splits a String only between two words and then creates the parallel stream from it.
     */
    private void processWordCounterInParallel(String SENTENCE) {
        System.out.println("---------------------------------------");
        System.out.println("Processing using the WordCounter In PARALLEL . . . ");
        Stream<Character> stream = IntStream.range(0, SENTENCE.length())
                .mapToObj(SENTENCE::charAt);
        System.out.println("Try to speed up the word-counting operation using a parallel stream");
        System.out.println("Found " + countWords(stream.parallel()) + " words.");
    }

    private void processWordUsingSpliterator(String SENTENCE) {
        System.out.println("------------------- :: Using Spliterator :: --------------------");
        Spliterator<Character> spliterator = new WordCounterSpliterator(SENTENCE);
        Stream<Character> stream = StreamSupport.stream(spliterator, true);
        System.out.println("Found " + countWords(stream) + " words");
    }
}
