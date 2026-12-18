package interviewprep.mathematical.prime;

import java.util.Locale;

/**
 * Source: https://stackoverflow.com/questions/26247466/java-prime-number-method
 *
 * To Calculate if number is a prime, but with only one correction to the limit.
 * You must add 1 to it, or it detects false positives.
 */
public class P03_PrimeLogic {

    public static void main(String[] args) {
        processNumbersForPrime();
    }

    private static void processNumbersForPrime() {
        System.out.println("**************************** Check prime number using various logic ****************************");
        long num = 4;
        System.out.println("Is " + num + " prime? " + String.valueOf(isPrime(num)).toUpperCase());
        System.out.println("Checking false positive scenario..");
        System.out.println("Is " + num + " prime? " + isPrime2(num));
    }

    // Make sure to have num >= 3
    private static boolean isPrime(long num) {
        if (num > 0 && num < 3)
            return true;

        double limit = Math.sqrt(num) + 1; // This +1 to help detect false positives.
        for (long i=2; i < limit; i++)
            if(num%i==0)
                return false;
        return true;
    }

    // This will detect false positives such as 4 or 9.
    private static boolean isPrime2(long num) {
        if (num > 0 && num < 3)
            return true;

        double limit = Math.sqrt(num);
        for (long i=2; i < limit; i++)
            if(num%i==0)
                return false;
        return true;
    }
}
