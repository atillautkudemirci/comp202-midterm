package q3;

//TODO: Create a class named EmailService.
public class EmailService implements NotificationService {
    public void sendEmail(String message) {

        System.out.println("Sending Email: " + message);
    }
}
//
//Requirements:
//
//Must implement NotificationService
//Print: "Sending Email: " + message
