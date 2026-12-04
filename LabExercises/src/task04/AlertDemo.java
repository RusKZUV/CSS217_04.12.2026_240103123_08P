package task04;

public class AlertDemo {
    public static void main(String[] args) {
        System.out.println("--- LOW ---");
        new InAppNotifier().sendAlertMessage("Disk usage at 70%");

        System.out.println("--- MEDIUM ---");
        new EmailNotifierDecorator(new InAppNotifier()).sendAlertMessage("API latency spiking");

        System.out.println("--- CRITICAL ---");
        Notifier critical = new SlackWebhookDecorator(
                new SmsNotifierDecorator(
                        new EmailNotifierDecorator(
                                new InAppNotifier())));
        critical.sendAlertMessage("Database down!");
    }
}