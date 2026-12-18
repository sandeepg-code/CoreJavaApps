package udemy.javainterviewmastery.java8programs;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/**
 * Problem Statement: Find the Age of a Person if the Birthday Date has Given.
 */
public class P079_CalculateAge {

    public static void main(String[] args) {

        // Creating a Scanner object to read the user input
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter your birthdate (YYYY-MM-DD): ");
            String birthDateString = scanner.nextLine();
            LocalDate birthDate = LocalDate.parse(birthDateString);

            // Get the current date
            LocalDate currentDate = LocalDate.now();

            Period age = Period.between(birthDate, currentDate);

            System.out.println("You are " + age.getYears() + " years old.");

        }
    }


}
