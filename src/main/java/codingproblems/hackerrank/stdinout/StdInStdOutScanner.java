package codingproblems.hackerrank.stdinout;

import java.util.Scanner;

public class StdInStdOutScanner {

    /**
     * Failed Test Cases:
     *  1.  2147483647
     *      235345345345.234534
     *          fsdfsdf   sdf
     *  2. -23123
     *      123123232
     *          m
     *
     *  3. 0
     *     0
     *      gmms
     *  4.  42
     *      3.1415
     *      Welcome to HackerRank's Java tutorials!
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i = scanner.nextInt();
        double d = scanner.nextDouble();
        scanner.nextLine();
        String s = scanner.nextLine();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);

        //scanner.close();
    }
}
