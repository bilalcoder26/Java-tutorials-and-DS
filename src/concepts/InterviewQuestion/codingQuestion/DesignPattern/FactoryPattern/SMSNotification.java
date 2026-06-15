package concepts.InterviewQuestion.codingQuestion.DesignPattern.FactoryPattern;

public class SMSNotification implements Notification{
    @Override
    public void notifyUser() {
        System.out.println("Sending sms Notification");
    }
}
