package interviewprep.mathematical.prime;

import java.util.stream.LongStream;

/**
 * Source: https://stackoverflow.com/questions/26247466/java-prime-number-method
 */
public class P02_PrimeUsingStream {

    public static void main(String[] args) {
        processNumberUsingStream();
    }

    private static void processNumberUsingStream() {
        long checkNumber = 2;
        System.out.println("************** Finding the prime number using the Java Stream. **************");
        System.out.println("Is " + checkNumber + " Prime? " + isPrime(checkNumber));
    }

    public static boolean isPrime(long num) {
        return num > 1 && LongStream.rangeClosed(2, (long) Math.sqrt(num)).noneMatch(div->num%div==0);
    }

}
