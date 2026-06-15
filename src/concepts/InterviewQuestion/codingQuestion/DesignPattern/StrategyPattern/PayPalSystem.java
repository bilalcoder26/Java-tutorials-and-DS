package concepts.InterviewQuestion.codingQuestion.DesignPattern.StrategyPattern;

public class PayPalSystem implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("paid " + amount + " using paypal");
    }
}
