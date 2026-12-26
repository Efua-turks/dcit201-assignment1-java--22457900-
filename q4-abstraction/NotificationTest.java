/*
 * Name: [Ewura Efua Besima Turkson]
 * Student ID: [22457900]
 * Question: Q4 - Abstraction
 */

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your registration has been confirmed. Thank you for using our service."));
        service.add(new EmailNotification("student@example.com",
                "Your examination timetable is now available."));
        service.add(new PushNotification("tok_123456789",
                "You have a new message."));
        service.add(new SmsNotification("12345",
                "This SMS has an invalid phone number."));

        String longMessage = "This is a long SMS message. ";
        longMessage = longMessage.repeat(7); // More than 160 characters.
        service.add(new SmsNotification("0559876543", longMessage));

        System.out.println("Sending notifications:");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling valid notifications:");
        service.scheduleAll("2026-12-27 09:00");
    }
}

