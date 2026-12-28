
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("\nEMAIL");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        phoneNumber = phone;
        characterLimit = limit;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phoneNumber,
             s.characterLimit);
    }

    void send() {
        System.out.println("\nSMS");
        String shortMessage = message;

        if (message.length() > characterLimit) {
            shortMessage = message.substring(0, characterLimit);
        }

        System.out.println("Phone: " + phoneNumber);
        System.out.println("Message: " + shortMessage);
    }
}

class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message,
                     String device, String priority) {
        super(recipient, message);
        deviceID = device;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceID, p.priority);
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class Q9 {
    public static void main(String[] args) {
        EmailNotification e = new EmailNotification(
            "Arun", "Welcome to Java", "Greetings", true);

        SMSNotification s = new SMSNotification(
            "Arun", "Welcome to Java Notification Service",
            "9876543210", 15);

        PushNotification p = new PushNotification(
            "Arun", "Welcome to Java", "DEV101", "High");

        EmailNotification eCopy = new EmailNotification(e);
        SMSNotification sCopy = new SMSNotification(s);
        PushNotification pCopy = new PushNotification(p);

        eCopy.send();
        sCopy.send();
        pCopy.send();
    }
}

