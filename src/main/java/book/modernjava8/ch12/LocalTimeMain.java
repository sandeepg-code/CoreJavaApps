package book.modernjava8.ch12;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class LocalTimeMain {
    public static void main(String[] args) {
        new LocalTimeMain().createAmdReadLocalTimeValues();
        new LocalTimeMain().bothLocalDateAndLocalTime();
    }

    private void createAmdReadLocalTimeValues() {
        System.out.println("------------ LocalTime Examples :: createAmdReadLocalTimeValues() --------------");
        LocalTime time = LocalTime.of(13, 45, 20);

        int hour = time.getHour();
        System.out.println("hour: " + hour);

        int minute = time.getMinute();
        System.out.println("minute: " + minute);

        int second = time.getSecond();
        System.out.println("second: " + second);

        System.out.println("-------------------------------------------------------------------------------");
    }

    private void bothLocalDateAndLocalTime() {
        System.out.println("--------------------- LocalDate and LocalTime parse example ------------------------");
        LocalDate date = LocalDate.parse("2017-09-21");
        LocalTime time = LocalTime.parse("13:45:20");
        System.out.println("LocalDate and LocalTime: " + date + " " + time);
        LocalDate dateNow = LocalDate.now();
        LocalTime timeNow = LocalTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("CURRENT LocalDate and LocalTime: " + dateNow.format(dateFormatter) + " " + timeNow.format(timeFormatter));
        System.out.println("------------------------------------------------------------------------------------");
    }
}
