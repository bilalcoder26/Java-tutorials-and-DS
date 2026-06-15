package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;

public class UserRegisteredEvent {
    private String userName;
    public UserRegisteredEvent(String userName){
        this.userName = userName;
    }
    public String getUserName(){
        return userName;
    }
}
