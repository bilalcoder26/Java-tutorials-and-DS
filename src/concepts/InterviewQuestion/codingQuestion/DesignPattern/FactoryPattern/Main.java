package concepts.InterviewQuestion.codingQuestion.DesignPattern.FactoryPattern;

public class Main {
    public static void main(String[] args) {
        // client calls factory instead of new keyword

        Notification notification1 = NotificationFactory.createNotification("EMAIL");
        notification1.notifyUser();
        Notification notification2 = NotificationFactory.createNotification("SMS");
        notification2.notifyUser();
    }
}
