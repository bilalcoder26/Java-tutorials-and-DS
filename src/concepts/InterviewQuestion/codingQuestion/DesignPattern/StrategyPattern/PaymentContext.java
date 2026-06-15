package concepts.InterviewQuestion.codingQuestion.DesignPattern.StrategyPattern;

public class PaymentContext {
    //Reference of strategy (loose coupling)
    private PaymentStrategy strategy;

    //set strategy at runTime
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }
    //Execute strategy
    public void pay(int amount){
        strategy.pay(amount);
    }
}
