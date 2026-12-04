package task04;

public class EmailNotifierDecorator extends NotifierDecorator {
    public EmailNotifierDecorator(Notifier n) { super(n); }

    @Override public void sendAlertMessage(String msg) {
        super.sendAlertMessage(msg);
        System.out.println("[Email] " + msg);
    }
}