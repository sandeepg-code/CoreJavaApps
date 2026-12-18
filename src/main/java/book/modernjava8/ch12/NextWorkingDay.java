package book.modernjava8.ch12;

import java.time.DayOfWeek;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAdjuster;

public class NextWorkingDay implements TemporalAdjuster {

    @Override
    public Temporal adjustInto(Temporal temporal) {

        // Read the current day.
        DayOfWeek dow = DayOfWeek.of(temporal.get(ChronoField.DAY_OF_WEEK));

        // Normally add one day
        int dayToAdd = 1;
        if (dow == DayOfWeek.FRIDAY) // But add three days if today is a Friday.
            dayToAdd = 3;
        else if (dow == DayOfWeek.SATURDAY) // Add two days if today is a Saturday.
            dayToAdd = 2;

        return temporal.plus(dayToAdd, ChronoUnit.DAYS); // Return the modified date adding the right number of days.
    }

    /**
     * This TemporalAdjuster normally moves a date forward one day, except when today is a Friday or Saturday, in which case it advances
     * the dates by three or two days, respectively.
     */

}
