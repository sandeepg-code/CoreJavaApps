package book.modernjava8.ch12;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class LocalDateTimeMain {

    public static void main(String[] args) {
        new LocalDateTimeMain().createAndReadLocalDateTimeValue();
    }

    /**
     * Creating a LocalDateTime directly or by combining a date and a time.
     */
    private void createAndReadLocalDateTimeValue() {
        LocalDateTime dt1 = LocalDateTime.of(2017, Month.SEPTEMBER, 21, 13, 45, 20);
        System.out.println("dt1: " + dt1);

        LocalDate date = LocalDate.parse("2017-09-21");
        LocalTime time = LocalTime.parse("13:45:20");
        LocalDateTime dt2 = LocalDateTime.of(date, time);
        System.out.println("dt2: " + dt2);

        LocalDateTime dt3 = date.atTime(13, 45, 20);
        System.out.println("dt3: " + dt3);

        LocalDateTime dt4 = date.atTime(time);
        System.out.println("dt4: " + dt4);

        LocalDateTime dt5 = time.atDate(date);
        System.out.println("dt5: " + dt5);
    }
}
