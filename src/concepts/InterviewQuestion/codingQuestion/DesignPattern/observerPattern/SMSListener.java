package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;

public class SMSListener implements EventListener{
    @Override
    public void update(UserRegisteredEvent event) {
        System.out.println("sms sent to user : " + event.getUserName());
    }
}
