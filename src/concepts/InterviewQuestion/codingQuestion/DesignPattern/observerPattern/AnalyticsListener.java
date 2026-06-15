package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;

public class AnalyticsListener implements EventListener{
    @Override
    public void update(UserRegisteredEvent event) {
        System.out.println("Analytics sent to user : " + event.getUserName());
    }
}
