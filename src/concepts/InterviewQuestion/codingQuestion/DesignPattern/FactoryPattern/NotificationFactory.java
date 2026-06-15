package concepts.InterviewQuestion.codingQuestion.DesignPattern.FactoryPattern;

public class NotificationFactory {
    public static Notification createNotification(String type){
        if(type == null){
            return null;
        }
        //Decide which object to create
        if(type.equalsIgnoreCase("EMAIL")){
            return new EmailNotification();
        }
        if(type.equalsIgnoreCase("SMS")){
            return new SMSNotification();
        }
        return null;
    }
}
