public class NotificationTest{
    public static void main(String[] args){
        NotificationService service = new NotificationService();

        SmsNotification sms = new SmsNotification("0241434567", "Hello! Dear customer.");
        SmsNotification longSms = new SmsNotification("0551234567", "Dear customer, your payment has been received successfully. " + "Thank you for choosing our services. We appreciate your " + "support and look forward to serving you again. " + "Have a wonderful day!");

        EmailNotification email = new EmailNotification("ama@gmail.com", "Welcome! Your account has been created successfully.");

        PushNotification push = new PushNotification("tok_12345678", "You have a new notification.");

        SmsNotification invalidSms = new SmsNotification("241234567", "This message has an invalid phone number.");

        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        System.out.println("     SENDING NOTIFICATIONS     ");

        double totalCost = service.sendAll();

        System.out.printf("Total notification cost: GHS " + totalCost);

        System.out.println("\n   SCHEDULING NOTIFICATIONS    ");

        service.scheduleAll("2026-12-25 10:00");

        Notification notification = new Notification("0241234567", "Hello, this is a test message.");



    }
}