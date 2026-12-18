package book.modernjava8.ch7;

/**
 * CONFIGURING THE THREAD POOL USED BY PARALLEL STREAMS
 *
 * Parallel streams internally use the default ForkJoinPool, which by default has as many threads
 * as you have processors, as returned by Runtime.getRuntime().availableProcessors();
 */
public class ConfigureThreadPool {

    public static void main(String[] args) {
        System.out.println("-------------------- Check Thread Pool --------------------");
        System.out.println("Current Available Processors: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Free Memory Runtime properties: " + Runtime.getRuntime().freeMemory());

        /*
        But you can change the size of this pool using the system property java.util.concurrent.ForkJoinPool.common.parallelism
        System.setProperty("java.util.concurrent.ForkJoinPool.common.parallelism", "12");
        */

    }
}
