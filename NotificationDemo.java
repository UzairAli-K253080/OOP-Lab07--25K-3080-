package Lab07;

class Notification {
    public void send() {
        System.out.println("Sending notification...");
    }
}
class EmailNotification extends Notification {
    @Override
    public void send() {
        System.out.println("Email: Sending email to user@example.com — Subject: Alert!");
    }
}
class SMSNotification extends Notification {
    @Override
    public void send() {
        System.out.println("SMS: Sending text message to +92-300-1234567.");
    }
}
class PushNotification extends Notification {
    @Override
    public void send() {
        System.out.println("Push: Sending push notification to mobile app.");
    }
}
public class NotificationDemo {
    public static void main(String[] args) {
        Notification[] alerts = {
                new EmailNotification(),
                new SMSNotification(),
                new PushNotification()
        };
        for (Notification n : alerts) {
            n.send();
        }
    }
}
