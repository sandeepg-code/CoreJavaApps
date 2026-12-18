package book.modernjava8.ch6;

/**
 * A More scientific benchmarking approach would be to use a framework such as Java Microbenchmark Harness (JMH), but we didn't
 * want to add the complexity of using such a framework here and, for this use case, the results provided by this small
 * benchmarking class are accurate enough.
 *
 */
public class CollectorHarness {
    public static void main(String[] args) {
        CollectorHarness chObj = new CollectorHarness();
        chObj.processPartitionPrime();
        chObj.processPrimeCollector();
    }

    private void processPartitionPrime() {
        System.out.println("\n--------------- In processPartitionPrime() --------------- ");
        long fastest = Long.MAX_VALUE;
        int n=1_000_000;
        //System.out.println("fastest: " + fastest);

        for (int i=0; i<10; i++) {
            long start = System.nanoTime();
            new PartitioningExamples().partitionPrimes(n);
            long duration = (System.nanoTime() - start) / n;

            if (duration < fastest)
                fastest = duration;
        }
        System.out.println("Fastest execution done in " + fastest + " milliseconds");
    }

    private void processPrimeCollector() {
        System.out.println("\n--------------- In processPrimeCollector() --------------- ");
        long fastest = Long.MAX_VALUE;
        int n=1_000_000;
        //System.out.println("fastest: " + fastest);

        for (int i=0; i<10; i++) {
            long start = System.nanoTime();
            new PartitioningExamples().partitionPrimeUsingPrimeNumbersCollector(n);
            long duration = (System.nanoTime() - start) / n;

            if (duration < fastest)
                fastest = duration;
        }
        System.out.println("Fastest execution done in " + fastest + " milliseconds");
    } // pg.171
}
