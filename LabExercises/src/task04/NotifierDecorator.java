package task04;

public abstract class NotifierDecorator implements Notifier {
    protected final Notifier wrappee;

    protected NotifierDecorator(Notifier n) { this.wrappee = n; }

    @Override public void sendAlertMessage(String msg) { wrappee.sendAlertMessage(msg); }
}