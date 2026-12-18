package book.modernjava8.ch12;

import java.time.*;
import java.time.chrono.HijrahDate;
import java.time.chrono.JapaneseDate;
import java.time.chrono.MinguoDate;
import java.time.chrono.ThaiBuddhistDate;
import java.util.Set;
import java.util.TimeZone;

/**
 * Working with different time zones and calendars
 */
public class TimezoneAndCalendarMain {

    private final int YEAR = 2014;
    private final int DAY_OF_MONTH = 18;
    private final int HOUR = 13;
    private final int MINUTES = 45;

    public static void main(String[] args) {
        new TimezoneAndCalendarMain().specificZones();
        new TimezoneAndCalendarMain().usingTimeZone();
        new TimezoneAndCalendarMain().usingInstant();
        new TimezoneAndCalendarMain().fixedZoneOffSet();
        new TimezoneAndCalendarMain().usingAlternateCalendarSystem();
    }

    private void specificZones() {
        System.out.println("----------- Zone IDs or Region ID -----------");
        ZoneId romeZone = ZoneId.of("Europe/Rome");
        System.out.println("zoneId of: " + romeZone);

        ZoneId zoneId = TimeZone.getDefault().toZoneId();
        System.out.println("Default ZoneId: " + zoneId);

        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        System.out.println("Total AvailableZoneIds: " + availableZoneIds.size());
        //availableZoneIds.stream().forEach(System.out::println);
    }

    /**
     * Applying a time zone to a point in time.
     */
    private void usingTimeZone() {
        System.out.println("-------------- usingTimeZone() ----------------");
        ZoneId romeZone = ZoneId.of("Europe/Rome");
        LocalDate date = LocalDate.of(YEAR, Month.MARCH, DAY_OF_MONTH);
        System.out.println("date: " + date);
        ZonedDateTime zdt1 = date.atStartOfDay(romeZone);
        System.out.println("ZonedDateTime: " + zdt1);

        LocalDateTime dateTime = LocalDateTime.of(YEAR, Month.MARCH, DAY_OF_MONTH, HOUR, MINUTES);
        System.out.println("dateTime: " + dateTime);
        ZonedDateTime zdt2 = dateTime.atZone(romeZone);
        System.out.println("ZonedDateTime2: " + zdt2);

        Instant instant = Instant.now();
        System.out.println("instant: " + instant);
        ZonedDateTime zdt3 = instant.atZone(romeZone);
        System.out.println("ZonedDateTime3: " + zdt3);
    }

    private void usingInstant() {
        System.out.println("------------- usingInstant() --------------");
        ZoneId romeZone = ZoneId.of("Europe/Rome");
        LocalDateTime localDateTime = LocalDateTime.of(YEAR, Month.MARCH, DAY_OF_MONTH, HOUR, MINUTES);
        //Instant instantFromDateTime = localDateTime.toInstant(romeZone); // Not working.
        ZoneId londonZone = ZoneId.of("Europe/London");

        Instant instant = Instant.now();
        System.out.println("instant: " + instant);
        LocalDateTime timeFromInstant = LocalDateTime.ofInstant(instant, romeZone);
        System.out.println("timeFromInstant: " + timeFromInstant);
        LocalDateTime londonTimeFromInstant = LocalDateTime.ofInstant(instant, londonZone);
        System.out.println("London TimeFromInstant: " + londonTimeFromInstant);
    }

    /**
     * Fixed offset from UTC/Greenwich
     * Common way to express a time zone is to use a fixed offset from UTC/Greenwich.
     */
    private void fixedZoneOffSet() {
        System.out.println("-------------- fixedZoneOffSet() --------------");
        ZoneOffset newYorkOffSet = ZoneOffset.of("-05:00"); // -05:00 corresponds to U.S. Eastern Standard Time.
        System.out.println("New York Zone OffSet: " + newYorkOffSet);

        LocalDateTime dateTime = LocalDateTime.of(YEAR, Month.MARCH, DAY_OF_MONTH, HOUR, MINUTES);
        System.out.println("local DateTime: " + dateTime);
        OffsetDateTime dateTimeInNewYork = OffsetDateTime.of(dateTime, newYorkOffSet);
        System.out.println("Offset DateTime: " + dateTimeInNewYork);
    }

    /**
     * Using alternative calendar systems.
     * The ISO-8601 calendar system is the de facto world civil calendar system.
     * Four Additional Calendar systems are provided in Java 8 are:
     *      ThaiBuddistDate, MinguoDate, JapaneseDate, and HijrahDate.
     */
    private void usingAlternateCalendarSystem() {
        System.out.println("---------------- usingAlternateCalendarSystem() -----------------");
        LocalDate date = LocalDate.of(YEAR, Month.MARCH, DAY_OF_MONTH);
        System.out.println("local date: " + date);

        JapaneseDate japaneseDate = JapaneseDate.from(date);
        System.out.println("Japanese Date: " + japaneseDate);

        MinguoDate minguoDate = MinguoDate.from(date);
        System.out.println("Minguo Date: " + minguoDate);

        ThaiBuddhistDate thaiBuddhistDate = ThaiBuddhistDate.from(date);
        System.out.println("ThaiBuddist Date: " + thaiBuddhistDate);

        HijrahDate hijrahDate = HijrahDate.from(date);
        System.out.println("Hijrah Date: " + hijrahDate);
    }
}
