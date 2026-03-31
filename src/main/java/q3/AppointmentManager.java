package q3;
//TODO: Remove direct dependency on SMSService
//Depend on NotificationService abstraction
//Use constructor injection
public class AppointmentManager {
    private NotificationService notifier;

    public AppointmentManager(NotificationService notifier){
        this.notifier = notifier;
    }

    public void notifyPatient(String message) {
        
        notifier.send(message);
    }
}

