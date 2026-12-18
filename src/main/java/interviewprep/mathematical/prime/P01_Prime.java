package interviewprep.mathematical.prime;

/**
 * Source: https://stackoverflow.com/questions/26247466/java-prime-number-method
 *
 */
public class P01_Prime {
    public static void main(String[] args) {
        processNumberForPrime();
        checkSingleNumberForPrime();
    }

    private static void processNumberForPrime() {
        System.out.println("Display all the prime numbers.\nPrime: \n");

        for (int i=1; i<=1000; i++) {
            if (isPrimeNumber(i)) {
                System.out.print(i+"\t");
            }
        }

    }

    private static void checkSingleNumberForPrime() {
        System.out.println("\nChecking single number as prime or not.");
        int checkPrimeNum = 7;
        System.out.println("Is " + checkPrimeNum + " Prime? " + isPrimeNumber(checkPrimeNum));
    }

    private static boolean isPrimeNumber(int i) {
        int factors = 0;
        int j = 1;

        while(j<=i) {
            if (i%j==0) {
              factors++;
            }
            j++;
        }

        return (factors == 2);
    }
}
