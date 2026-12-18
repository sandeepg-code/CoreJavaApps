package book.modernjava8.ch12;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.Locale;

public class DateTimeFormatterMain {

    private final int YEAR = 2014;
    private final int MONTH = 3;
    private final int DAY_OF_MONTH = 18;

    public static void main(String[] args) {
        new DateTimeFormatterMain().printAndParseDateTimeObj();
        new DateTimeFormatterMain().createDateTimeFormatterPattern();
        new DateTimeFormatterMain().createLocalizedDateTimeFormatter();
        new DateTimeFormatterMain().usingDateTimeFormatterBuilder();
    }

    private void printAndParseDateTimeObj() {
        LocalDate date = LocalDate.of(YEAR, MONTH, DAY_OF_MONTH);
        System.out.println("date: " + date);

        String s1 = date.format(DateTimeFormatter.BASIC_ISO_DATE);
        System.out.println("BASIC_ISO_DATE: " + s1);

        String s2 = date.format(DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.println("ISO_LOCAL_DATE: " + s2);

        LocalDate date1 = LocalDate.parse("20140318", DateTimeFormatter.BASIC_ISO_DATE);
        System.out.println("date1: " + date1);

        LocalDate date2 = LocalDate.parse("2014-03-18", DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.println("date2: " + date2);
    }

    private void createDateTimeFormatterPattern() {
        System.out.println("------------- createDateTimeFormatterPattern() ----------------");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate date1 = LocalDate.of(YEAR, MONTH, DAY_OF_MONTH);
        System.out.println("date1: " + date1);

        String formattedDate = date1.format(formatter);
        System.out.println("formattedDate: " + formattedDate);

        LocalDate date2 = LocalDate.parse(formattedDate, formatter);
        System.out.println("date2: " + date2);
    }

    private void createLocalizedDateTimeFormatter() {
        System.out.println("--------------- createLocalizedDateTimeFormatter() --------------");
        DateTimeFormatter italianFormatter = DateTimeFormatter.ofPattern("d. MMMM yyyy", Locale.ITALIAN);
        System.out.println("italianFormatter: " + italianFormatter);

        LocalDate date1 = LocalDate.of(YEAR, MONTH, DAY_OF_MONTH);
        System.out.println("date1: " + date1);

        String formattedDate = date1.format(italianFormatter);
        System.out.println("formattedDate: " + formattedDate);

        LocalDate date2 = LocalDate.parse(formattedDate, italianFormatter);
        System.out.println("date2: " + date2);
    }

    private void usingDateTimeFormatterBuilder() {
        System.out.println("------- usingDateTimeFormatterBuilder --------");
        DateTimeFormatter italianFormatter = new DateTimeFormatterBuilder()
                .appendText(ChronoField.DAY_OF_MONTH)
                .appendLiteral(". ")
                .appendText(ChronoField.MONTH_OF_YEAR)
                .appendLiteral(" ")
                .appendText(ChronoField.YEAR)
                .parseCaseInsensitive()
                .toFormatter(Locale.ITALIAN);
        System.out.println("italianFormatter: " + italianFormatter);
    }
}
