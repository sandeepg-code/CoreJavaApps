package book.modernjava8.ch7;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.stream.LongStream;

public class ForkJoinMain {

    public static void main(String[] args) {
        long num = 10001;
        System.out.println(ForkJoinMain.forkJoinSum(num));
    }

    /**
     *
     * @param n
     * @return
     *
     * Writing a method performing a parallel sum of the first n natural numbers is now straightforward. You need
     * to pass the desired array of numbers to the constructor of ForkJoinSumCalculator.
     */
    public static long forkJoinSum(long n) {
        System.out.println("In forkJoinSum() . . .");
        long[] numbers = LongStream.rangeClosed(1,n).toArray();
        ForkJoinTask<Long> task = new ForkJoinSumCalculator(numbers);
        return new ForkJoinPool().invoke(task);
    }
}
