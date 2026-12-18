package book.modernjava8.ch12;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoField;


public class LocalDateMain {
    public static void main(String[] args) {
        new LocalDateMain().createAndReadLocalDateValues();
        new LocalDateMain().readLocalDateValueUsingTemporalField();
    }

    /**
     * Creating a LocalDate and reading its values
     */
    private void createAndReadLocalDateValues() {
        System.out.println("------------- LocalDate Examples :: createAndReadLocalDateValues() ---------------");
        LocalDate date = LocalDate.of(2017, 9, 21);
        System.out.println(date);

        int year = date.getYear();
        System.out.println("year: " + year);

        Month month = date.getMonth();
        System.out.println("Month: " + month + " -- month value: " + month.getValue());

        int dayOfMonth = date .getDayOfMonth();
        System.out.println("dayOfMonth: " + dayOfMonth);

        int dayOfYear = date.getDayOfYear();
        System.out.println("dayOfYear: " + dayOfYear);

        DayOfWeek dayOfWeek = date.getDayOfWeek();
        System.out.println("dayOfWeek: " + dayOfWeek);

        int lengthOfMonth = date.lengthOfMonth();
        System.out.println("lengthOfMonth: " + lengthOfMonth);

        int lengthOfYear = date.lengthOfYear();
        System.out.println("lengthOfYear: " + lengthOfYear);

        boolean isLeapYear = date.isLeapYear();
        System.out.println("Is " + year + " a leap year? " + isLeapYear);

        // Obtain the current date from the system clock using the now factory method.
        LocalDate today = LocalDate.now();
        System.out.println("Current System Date time: " + today);

        System.out.println("---------------------------------------------------------- ");
    }

    /**
     * Reading LocalDate values by using a TemporalField.
     * --> You can also access the same information by passing a TemporalField to the get() method.
     * --> The TemporalField is an interface defining how to access the value of a specified field of a temporal object.
     * --> The ChronoField enumeration implements this interface, so you can conveniently use an element of that enumeration with the get() method.
     */
    private void readLocalDateValueUsingTemporalField() {
        System.out.println("----------------------- LocalDate Examples :: readLocalDateValueUsingTemporalField() ----------------------------------");
        LocalDate date = LocalDate.of(2017, 9, 21);

        int year = date.get(ChronoField.YEAR);
        System.out.println("year: " + year);

        int month = date.get(ChronoField.MONTH_OF_YEAR);
        System.out.println("month: " + month);

        int day = date.get(ChronoField.DAY_OF_MONTH);
        System.out.println("day: " + day);

        System.out.println("---------------------------------------------------------- ");
    }
}
