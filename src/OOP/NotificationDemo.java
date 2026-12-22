class Notification {
    String recipient;

    Notification(String recipient) {
        this.recipient = recipient;
    }

    void send(String message) {
        System.out.println("Sending notification to: " + recipient);
    }
}

class EmailNotification extends Notification {

    EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending email to: " + recipient + " Subject: " + message);
    }
}

class WhatsappNotification extends Notification {

    WhatsappNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending Whatsapp to: " + recipient + " Subject: " + message);
    }
}

class SmsNotification extends Notification {

    SmsNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending SMS to: " + recipient + " Subject: " + message);
    }
}

public class NotificationDemo {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification("Tushar@gmail.com");
        WhatsappNotification whatsapp = new WhatsappNotification("Hi....");
        SmsNotification sms = new SmsNotification("+91 9352311610");

        email.send("Your order is out for delivery");
        whatsapp.send("Your order is out for delivery");
        sms.send("Your order is out for delivery");
    }
}