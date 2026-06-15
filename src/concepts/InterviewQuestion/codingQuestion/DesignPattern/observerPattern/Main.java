package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;

public class Main {
    public static void main(String[] args) {
        EventBus eventBus = new EventBus();

        //REGISTER listeners
        eventBus.register(new EmailListener());
        eventBus.register(new SMSListener());
        eventBus.register(new AnalyticsListener());

        // fire event
        UserRegisteredEvent event = new UserRegisteredEvent("Bilal");
        eventBus.notifyListeners(event);
    }
}
