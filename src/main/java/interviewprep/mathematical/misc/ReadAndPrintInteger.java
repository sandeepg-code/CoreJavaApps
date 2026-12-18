package interviewprep.mathematical.misc;

import java.util.Scanner;

/**
 * Source: https://www.geeksforgeeks.org/how-to-read-and-print-an-integer-value-in-java/?ref=lbp
 */
public class ReadAndPrintInteger {
    public static void main(String[] args) {
        int num;
        System.out.println("Enter the integer: ");

        Scanner s = new Scanner(System.in);
        num = s.nextInt();

        System.out.println("Entered integer is " + num);

    }
}
