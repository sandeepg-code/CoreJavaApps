package udemy.javaspringboot;

/**
 * Learning Objective: Use Java's Date-Time APIto compare dates and times, calculate durations, and detect scheduling conflicts.
 */

import java.time.Duration;
import java.time.LocalDateTime;

class Appointment {

    LocalDateTime start;
    LocalDateTime end;

    Appointment(LocalDateTime start, LocalDateTime end) {
        // TODO: initialize start and end
        this.start = start;
        this.end = end;
    }

    long durationInMinutes() {
        if (start == null || end == null)
            return 0;
        return Duration.between(start,end).toMinutes();
    }

    boolean overlaps(Appointment other) {
        if (other == null || this.start == null || this.end == null
                || other.start == null || other.end == null)
        return false;
        return this.start.isBefore(other.end) && other.start.isBefore(this.end);
        // return start.isBefore(other.end) && end.isAfter(other.start);
    }

    boolean isUpcoming(LocalDateTime now) {
        if (this.start == null || now == null)
            return false;
        return this.start.isAfter(now);
    }
}

public class Ex14_CheckAppointmentAvailability {
    public static void main(String[] args) {
        LocalDateTime startTime = LocalDateTime.of(2026, 10, 22, 14, 0);  // 2:00 PM
        LocalDateTime endTime = LocalDateTime.of(2026, 10, 22, 15, 25);    // 3:25 PM
        Appointment appointment = new Appointment(startTime, endTime);

        System.out.println(appointment.durationInMinutes() + " minutes");

        LocalDateTime otherstartTime = LocalDateTime.of(2026, 10, 22, 15, 30);  // 2:30 PM
        LocalDateTime otherendTime = LocalDateTime.of(2026, 10, 22, 16, 55);    // 3:35 PM
        Appointment otherAppointment = new Appointment(otherstartTime, otherendTime);
        System.out.println("Is Overlap? " + appointment.overlaps(otherAppointment));

        LocalDateTime now2 = LocalDateTime.of(2026, 10, 22, 13, 0);  // 2:30 PM
        System.out.println("Is Upcoming Appointment? " + appointment.isUpcoming(now2));

        LocalDateTime now = LocalDateTime.of(2026, 10, 22, 10, 0); // 10:00 AM

        // 1. Starts strictly after (10:15 AM)
        Appointment appt1 = new Appointment(now.plusMinutes(15), now.plusHours(1));
        System.out.println("Starts after: " + appt1.isUpcoming(now)); // Expected: true

        // 2. Starts exactly at 'now' (10:00 AM)
        Appointment appt2 = new Appointment(now, now.plusHours(1));
        System.out.println("Starts exactly at now: " + appt2.isUpcoming(now)); // Expected: false

        // 3. Already started in the past (09:45 AM)
        Appointment appt3 = new Appointment(now.minusMinutes(15), now.plusHours(1));
        System.out.println("Starts in the past: " + appt3.isUpcoming(now)); // Expected: false

    }
}
