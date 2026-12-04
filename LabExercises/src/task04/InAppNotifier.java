package task04;

public class InAppNotifier implements Notifier {
    @Override public void sendAlertMessage(String msg) {
        System.out.println("[InApp] " + msg);
    }
}