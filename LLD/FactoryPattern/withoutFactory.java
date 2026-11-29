package LLD.FactoryPattern;

// Common interface for all notification types
interface Notification {
    void send(String message);
}

// Concrete implementation for Email notifications
class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

//  Concrete implementation for SMS notifications
class SMSNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}
// Concrete implementation for WhatsApp notifications
class WhatsAppNotification implements Notification {
    public void send(String message) {
        System.out.println("WhatsApp: " + message);
    }
}

//  Client class that uses the notification objects

class WithoutFactory {
    public static void main(String[] args) {

        // Client directly creates the required notification object
        Notification notification = new EmailNotification();

        // Send the notification
        notification.send("Your order has been placed.");
    }
}

/*
What's happening?
1. OrderService receives the notification type.
2. It checks the type using if-else.
3. It creates the corresponding object.
4. It calls the send method
 */