package concepts.InterviewQuestion.codingQuestion.DesignPattern.StrategyPattern;

public interface PaymentStrategy {
    //common method for all payment types
    void pay(int amount);
}
