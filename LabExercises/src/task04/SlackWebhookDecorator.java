package task04;

public class SlackWebhookDecorator extends NotifierDecorator {
    public SlackWebhookDecorator(Notifier n) { super(n); }

    @Override public void sendAlertMessage(String msg) {
        super.sendAlertMessage(msg);
        System.out.println("[Slack] " + msg);
    }
}
