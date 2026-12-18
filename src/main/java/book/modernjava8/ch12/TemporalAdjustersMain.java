package book.modernjava8.ch12;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

import static java.time.temporal.TemporalAdjusters.*;

public class TemporalAdjustersMain {
    public static void main(String[] args) {
        new TemporalAdjustersMain().workingWithTemporalAdjusters();
        new TemporalAdjustersMain().factoryMethodsOfTemporalAdjusters();
        new TemporalAdjustersMain().implementingCustomTemporalAdjusterQuiz();
    }

    private void workingWithTemporalAdjusters() {
        System.out.println("---------------------------- workingWithTemporalAdjusters() ----------------------------------");
        LocalDate date1 = LocalDate.of(2014, 3, 18);
        System.out.println("date1: " + date1 + " -- DayOfWeek: " + date1.getDayOfWeek());

        LocalDate date2 = date1.with(nextOrSame(DayOfWeek.SUNDAY));
        System.out.println("date2: " + date2 + " -- DayOfWeek: " + date2.getDayOfWeek());

        LocalDate date3 = date2.with(lastDayOfMonth());
        System.out.println("date3: " + date3 + " -- DayOfWeek: " + date3.getDayOfWeek());
    }

    private void factoryMethodsOfTemporalAdjusters() {
        System.out.println("---------------------------- factoryMethodsOfTemporalAdjusters() ----------------------------------");
        LocalDate date1 = LocalDate.now();
        System.out.println("date1: " + date1 + " -- DayOfWeek: " + date1.getDayOfWeek());

        LocalDate date2 = date1.with(dayOfWeekInMonth(date1.get(ChronoField.DAY_OF_WEEK), date1.getDayOfWeek()));
        System.out.println("date2: " + date2 + " -- date1.get(ChronoField.DAY_OF_WEEK): " + date1.get(ChronoField.DAY_OF_WEEK) + ", date1.getDayOfWeek: " + date1.getDayOfWeek());
        date2 = date1.with(dayOfWeekInMonth(-5,date1.getDayOfWeek()));
        System.out.println("date2: " + date2 + " -- ordinal=-5, " + date1.getDayOfWeek());
        date2 = date1.with(dayOfWeekInMonth(1,date1.getDayOfWeek()));
        System.out.println("date2: " + date2 + " -- ordinal=1, " + date1.getDayOfWeek());
        date2 = date1.with(dayOfWeekInMonth(5,date1.getDayOfWeek()));
        System.out.println("date2: " + date2 + " -- ordinal=5, " + date1.getDayOfWeek());

        LocalDate date3 = date1.with(firstDayOfMonth());
        System.out.println("date3: " + date3);

        LocalDate date4 = date1.with(firstDayOfNextMonth());
        System.out.println("date4: " + date4);

        LocalDate date5 = date1.with(firstDayOfYear());
        System.out.println("date5: " + date5 + " -- Day: " + date5.getDayOfWeek());

        LocalDate date6 = date1.with(firstInMonth(date1.getDayOfWeek()));
        System.out.println("date6: " + date6 + " -- " + date1.getDayOfWeek());

        LocalDate date7 = date1.with(lastDayOfMonth());
        System.out.println("lastDayOfMonth: " + date7 + " -- " + date7.getDayOfWeek());

        LocalDate date8 = date1.with(lastDayOfYear());
        System.out.println("lastDayOfYear: " + date8 + " -- " + date8.getDayOfWeek() + " -- date1: " + date1);

        LocalDate date9 = date1.with(lastInMonth(date1.getDayOfWeek()));
        System.out.println("lastInMonth: " + date9 + " -- " + date9.getDayOfWeek() );

        /**
         * next() / previous():
         * Creates a new date set to the first occurrence of the specified day of week after/before the date being adjusted.
         */
        LocalDate date10 = date1.with(next(date1.getDayOfWeek()));
        System.out.println("next: " + date10 + " -- " + date10.getDayOfWeek());

        LocalDate date11 = date1.with(previous(date1.getDayOfWeek()));
        System.out.println("previous: " + date11 + " -- " + date11.getDayOfWeek());

        /**
         * nextOrSame() / previousOrSame():
         * Creates a new date set to the first occurrence of the specified day of week after/before the date being adjusted
         * unless it's already on that day, in which case the same object is returned.
         */
        LocalDate date12 = date1.with(nextOrSame(date1.getDayOfWeek()));
        System.out.println("nextOrSame: " + date12 + " -- " + date12.getDayOfWeek());

        LocalDate date13 = date1.with(previousOrSame(date1.getDayOfWeek()));
        System.out.println("previousOrSame: " + date13 + " -- " + date13.getDayOfWeek());

    }

    /**
     * Implementing a custom TemporalAdjuster.
     * Develop a class named NextWorkingDay, implementing the TemporalAdjuster interface that moves a date forward by one day but skips Saturdays
     * and Sundays. Using
     *        date = date.with(new NextWorkingDay());
     * should move the date to the next day, if this day is between Monday and Friday, but to the next Monday if it's a Saturday or a Sunday.!
     */
    private void implementingCustomTemporalAdjusterQuiz() {

        System.out.println(" ------------------ :: Implementing a custom TemporalAdjuster :: ---------------------");
        LocalDate date = LocalDate.now();
        System.out.println("current date: " + date);
        //date = date.minusDays(2);
        date = date.plusDays(1);
        System.out.println("current date+1: " + date);

        //Note that because a TemporalAdjuster is a functional interface, you could pass the behaviour of this adjuster in a lambda expression.
        date = date.with(temporal -> {
           DayOfWeek dow = DayOfWeek.of(temporal.get(ChronoField.DAY_OF_WEEK));
           int dayToAdd = 1;
           if (dow == DayOfWeek.FRIDAY)
               dayToAdd = 3;
           else if (dow == DayOfWeek.SATURDAY)
                dayToAdd = 2;
           return temporal.plus(dayToAdd, ChronoUnit.DAYS);
        });
        System.out.println("Next Working Date: " + date + " -- Day: " + date.getDayOfWeek());

        /**
         * You're likely to want to apply this manipulation to a date in several points of your code, and for this reason, we suggest encapsulating its logic
         * in a proper class, as we did here.
         * Do the same for all the manipulations you use frequently. You'll end up with a small library of adjusters that you and your team can easily reuse in your codebase.
         */
        LocalDate currentDate = LocalDate.now();
        currentDate = currentDate.with(new NextWorkingDay());
        System.out.println("Next Working Date(using new NextWorkingDay()): " + currentDate + " -- " + currentDate.getDayOfWeek());

        /**
         * If you want to define the TemporalAdjuster with a lambda expression, it's preferable to do so by using the ofDateAdjuster static factory of the
         * TemporalAdjusters class, which accepts a UnaryOperator<LocalDate> as follows:
         */
        TemporalAdjuster nextWorkingDay = TemporalAdjusters.ofDateAdjuster(
          temporal -> {
                   DayOfWeek dow = DayOfWeek.of(temporal.get(ChronoField.DAY_OF_WEEK));
                   int dayToAdd = 1;
                   if (dow == DayOfWeek.FRIDAY)
                       dayToAdd = 3;
                   else if (dow == DayOfWeek.SATURDAY)
                       dayToAdd = 2;
                   return temporal.plus(dayToAdd, ChronoUnit.DAYS);
          });
        LocalDate currentDate2 = LocalDate.now();
        currentDate2 = currentDate.with(nextWorkingDay);
        System.out.println("Next working date: " + currentDate2 + " -- Day: " + currentDate2.getDayOfWeek());

    }
}
