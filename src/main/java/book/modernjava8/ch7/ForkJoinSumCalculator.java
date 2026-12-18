package book.modernjava8.ch7;

import java.util.concurrent.RecursiveTask;

/**
 * Executing a parallel sum using the fork/join framework
 */
public class ForkJoinSumCalculator extends RecursiveTask<Long> {

    private final long[] numbers;
    private final int start;
    private final int end;
    public static final long THRESHOLD = 10_000;

    public ForkJoinSumCalculator(long[] numbers) {
        this(numbers, 0, numbers.length);
    }

    private ForkJoinSumCalculator(long[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        System.out.println("In compute()...");
        int length = end - start;
        if (length <= THRESHOLD) {
            return computeSequentially();
        }

        System.out.println("ForkJoin logic will trigger for input > THRESHOLD("+THRESHOLD+"): " + length);
        ForkJoinSumCalculator leftTask = new ForkJoinSumCalculator(numbers, start, start + length/2);
        leftTask.fork();
        System.out.println("leftTask: " + leftTask);

        // Creates a subtask to sum the second half of the array
        ForkJoinSumCalculator rightTask = new ForkJoinSumCalculator(numbers, start + length/2, end);
        System.out.println("rightTask: " + rightTask);

        // Executes this second subtask synchronously, potentially allowing further recursive splits
        Long rightResult = rightTask.compute();
        System.out.println();

        Long leftResult = leftTask.join();

        return leftResult + rightResult;
    }

    private Long computeSequentially() {
        long sum = 0;
        for (int i=start; i<end; i++) {
            sum += numbers[i];
        }
        return sum;
    }
}
