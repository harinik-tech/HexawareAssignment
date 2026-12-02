
interface Notifier {

    // Abstract method
    void send(String message);

    // Default method
    default void notificationStatus() {

        System.out.println("Notification sent successfully");
    }

    // Static helper method
    static void showInfo() {

        System.out.println("Customer Notification System");
    }
}

// Email implementation
class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {

        System.out.println("Email Notification: " + message);
    }
}

// SMS implementation
class SmsNotifier implements Notifier {

    @Override
    public void send(String message) {

        System.out.println("SMS Notification: " + message);
    }
}

public class Task4Notifier {

    public static void main(String[] args) {

        System.out.println("EMAIL NOTIFICATION");

        Notifier email = new EmailNotifier();

        email.send("Welcome Arun!");

        email.notificationStatus();


        System.out.println("\nSMS NOTIFICATION");

        Notifier sms = new SmsNotifier();

        sms.send("Your order is confirmed!");

        sms.notificationStatus();


        System.out.println("\nSTATIC METHOD");

        Notifier.showInfo();
    }
}
