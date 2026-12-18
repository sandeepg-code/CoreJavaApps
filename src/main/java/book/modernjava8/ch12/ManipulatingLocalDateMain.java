package book.modernjava8.ch12;

import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;

public class ManipulatingLocalDateMain {
    public static void main(String[] args) {
        new ManipulatingLocalDateMain().manipulatingLocalDate();
        new ManipulatingLocalDateMain().manipulatingLocalDateInDeclarativeManner();
        new ManipulatingLocalDateMain().manipulatingDatesQuiz();
    }

    private void manipulatingLocalDate() {
        System.out.println("------------------- Manipulating LocalDate ------------------------");
        LocalDate date1 = LocalDate.of(2017, 9, 21);
        System.out.println("date1: " + date1);

        LocalDate date2 = date1.withYear(2011);
        System.out.println("date2: " + date2);

        LocalDate date3 = date2.withDayOfYear(25);
        System.out.println("date3: " + date3);

        LocalDate date4 = date3.with(ChronoField.MONTH_OF_YEAR, 2);
        System.out.println("date4: " + date4);
    }

    private void manipulatingLocalDateInDeclarativeManner() {
        System.out.println("------------------- Manipulating LocalDate In Declarative Manner ------------------------");
        LocalDate date1 = LocalDate.of(2017, 9, 21);
        System.out.println("date1: " + date1);

        LocalDate date2 = date1.plusWeeks(1);
        System.out.println("date2: " + date2);

        LocalDate date3 = date2.minusWeeks(1);
        System.out.println("date3: " + date3);

        LocalDate date4 = date2.minusYears(6);
        System.out.println("date4: " + date4);

        LocalDate date5 = date4.plus(6, ChronoUnit.MONTHS);
        System.out.println("date5: " + date5);
    }

    private void manipulatingDatesQuiz() {
        System.out.println("--------------- Manipulating Date Quiz --------------- ");
        // What will the value of the date variable be after the following manipulations?
        LocalDate date = LocalDate.of(2014, 3, 18); // 2014-03-18
        date = date.with(ChronoField.MONTH_OF_YEAR, 9); // 2014-09-18
        date = date.plusYears(2).minusDays(10); // 2016-09-08
        date.withYear(2011); // 2011-09-08
        System.out.println("Quiz date: " + date); // ===> 2011-09-08  :: WRONG Answer.
        /**
         * You can also concatenate more manipulations in a single statement, because every change creates a new LocalDate object,
         * and the subsequent invocation manipulates the object created by the former one.
         *
         * Finally, the last statement  in this code snippet has no observable effect because as usual, it creates a new LocalDate instance,
         * but we're not assigning this new value to any variable.
         *
         * ======> date = date.withYear(2011); // Would've got the date = 2011-09-08
         */
    }
}
