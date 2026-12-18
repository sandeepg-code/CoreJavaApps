package udemy.javaspringboot;

/**
 * Learning Objective: Define a common interface and create multiple implementations that follow the same contract.
 */
interface NotificationService {
    String send(String recipient, String message);
}

class EmailNotification implements NotificationService {

    @Override
    public String send(String recipient, String message) {
        return "Email sent to " + recipient + ": " + message; // TODO
    }
}

class SmsNotification implements NotificationService {

    @Override
    public String send(String recipient, String message) {
        return "SMS sent to " + recipient + ": " + message; // TODO
    }
}

class PushNotification implements NotificationService {

    @Override
    public String send(String recipient, String message) {
        return "Push notification sent to " + recipient + ": " + message; // TODO
    }
}

public class Ex8_BuildNotificationSystem {
    public static void main(String[] args) {
        NotificationService emailService = new EmailNotification();
        System.out.println(emailService.send("sandeepgabhale@gmail.com", "Hello there!"));

        NotificationService smsService = new SmsNotification();
        System.out.println(smsService.send("9860858382", "Meet me in office!"));

        NotificationService pushNotification = new PushNotification();
        System.out.println(pushNotification.send("Ankush", "Update the Android with latest Security updates."));
    }
}
