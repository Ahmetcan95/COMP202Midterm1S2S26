package q1;

public class NotificationService implements Notifier {

    private static NotificationService instance;

    private NotificationService() {
        // private constructor
        if(instance==null) {
            instance = new NotificationService();
        }else{
            throw new RuntimeException();
        }
    }

    public static NotificationService getInstance() {
        // TODO:
        // Ensure only one instance is created

       return instance;
    }

    public void sendNotification(Notifier notifier, String message) {

        notifier.send(message);
    }

    @Override
    public void send(String message) {

    }
}
