package interviewprep.hackerearth.basic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 * Problem
 * You have been given a positive integer N. You need to find and print the Factorial of this number.
 * The Factorial of a positive integer N refers to the product of all number in the range from 1 to N. You can read more about the factorial of a number here.
 *
 * Input Format:
 * The first and only line of the input contains a single integer N denoting the number whose factorial you need to find.
 *
 * Output Format
 * Output a single line denoting the factorial of the number N.
 *
 * Constraints: 1 <= N <= 10
 *
 * Sample Input: 2
 * Sample Output: 2
 */
public class Factorial {
    public static void main(String[] args) {

        // BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            String num = br.readLine();
            System.out.println(num);

            if (num != null && !num.isEmpty()) {
                int factorial = new Factorial().factorial(Integer.parseInt(num));
                System.out.println("factorial = " + factorial);
            }

            // Scanner
            /*Scanner s = new Scanner(System.in);
            String scnStr = s.nextLine();
            System.out.println(scnStr);*/

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public int factorial(int num) {
        int result = 0;

        if (num == 0 || num == 1)
            return 1;
        else if (num == 2)
            return 2;
        else
            result = num * factorial(num-1);

        System.out.println("num = " + num);
        return result;
    }
}
