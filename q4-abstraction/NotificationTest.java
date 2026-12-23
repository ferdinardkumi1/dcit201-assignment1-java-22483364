// Name: Abofour Ferdinard Kumi | ID: 22483364 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0207654321", "A".repeat(200)));
        service.add(new EmailNotification("student@ug.edu.gh", "Your results are ready."));
        service.add(new PushNotification("tok_abc123456", "Assignment due soon."));
        service.add(new SmsNotification("12345", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-10 09:00");
    }
}