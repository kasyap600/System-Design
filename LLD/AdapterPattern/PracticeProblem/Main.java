package AdapterPattern.PracticeProblem;
//Notification Integration System

interface NotificationService {
    void sendNotification(String message);
}

class EmailNotification implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email sent: " + message);
    }
}

class ExternalSMSProvider {
    public void sendSMS(String phoneNumber, String message) {
        System.out.println(
            "SMS sent to " + phoneNumber + ": " + message
        );
    }
}

class SMSAdapter implements NotificationService {

    private  ExternalSMSProvider externalSMSProvider;
    private String phoneNumber;

    public SMSAdapter(ExternalSMSProvider externalSMSProvider,String phoneNumber){
        this.externalSMSProvider=externalSMSProvider;
        this.phoneNumber=phoneNumber;
    }
    @Override 
    public void sendNotification(String message){
        externalSMSProvider.sendSMS(phoneNumber, message);
    }
}


class Main {
    public static void main(String[] args){
        String message = "Your order has been placed.";
        NotificationService email=new EmailNotification();
        email.sendNotification(message);
        ExternalSMSProvider provider = new ExternalSMSProvider();

        NotificationService sms=new SMSAdapter(provider,"916303176336");
        //The client only interacts with NotificationService.
        // It doesn't need to know how the external SMS provider works.
        // This is the main purpose of Adapter Pattern: make incompatible interfaces work together without changing the existing classes.
        sms.sendNotification(message);

    }
}
