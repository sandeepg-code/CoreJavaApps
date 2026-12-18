package udemy.javaspringboot;

/*

Array and String Utilities
Complete the four static methods in ArrayUtils:
sum(int[] numbers) returns the total of all numbers (0 for an empty array).
max(int[] numbers) returns the largest number. Throw an IllegalArgumentException if the array is empty.
average(int[] numbers) returns the average as a double (0.0 for an empty array).
countVowels(String text) counts the vowels a, e, i, o and u, ignoring case. Return 0 if text is null.
*/

public class Ex2_ArrayStringUtilities {
    public static void main(String[] args) {
        int[] numbers = { 1,2,3,4,5};
        int[] numbers2 = null;
        String text = "Sandeep";
        System.out.println("Sum: " + sum(numbers2));
        System.out.println("Max: " + max(numbers));
        System.out.println("Avg: " + average(numbers));
        System.out.println("Vowels: " + countVowels(text));
    }

    static int sum(int[] numbers) {
        // TODO
        if (numbers != null && numbers.length != 0) {
            {
                int numTotal = 0;
                for (int n : numbers)
                    numTotal += n;
                return numTotal;
            }
        }
        return 0;
    }

    static int max(int[] numbers) {
        // TODO: throw IllegalArgumentException for an empty array
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int maxNum = numbers[0];
        for (int i=0; i<numbers.length; i++) {
            if (numbers[i] > maxNum) {
                maxNum = numbers[i];
            }
        }
        return maxNum;
    }

    static double average(int[] numbers) {
        // TODO
        if (numbers != null && numbers.length != 0) {
            {
                /*double avgNum = 0;
                for (int n : numbers)
                    avgNum += n;*/
                return (double) sum(numbers)/numbers.length;
            }
        }
        return 0.0;
    }

    static int countVowels(String text) {
        // TODO: ignore case, return 0 for null
        if (text != null && text.length() > 0) {
            char[] chArr = text.toCharArray();
            int cnt = 0;
            for (char c:chArr) {
                if ("aeiouAEIOU".indexOf(c) >= 0) {
                    cnt++;
                }
            }
            return cnt;
        }
        return 0;
    }
}
