package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;

public class EmailListener implements EventListener{
    @Override
    public void update(UserRegisteredEvent event) {
        System.out.println("Email sent to user : " + event.getUserName());
    }
}
