package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;
//all listeners must implement this
public interface EventListener {
    void update(UserRegisteredEvent event);
}
