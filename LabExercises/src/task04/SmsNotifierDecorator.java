package task04;

public class SmsNotifierDecorator extends NotifierDecorator {
    public SmsNotifierDecorator(Notifier n) { super(n); }

    @Override public void sendAlertMessage(String msg) {
        super.sendAlertMessage(msg);
        System.out.println("[SMS] " + msg);
    }
}