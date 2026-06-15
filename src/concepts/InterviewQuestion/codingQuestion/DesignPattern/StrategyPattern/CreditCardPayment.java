package concepts.InterviewQuestion.codingQuestion.DesignPattern.StrategyPattern;

public class CreditCardPayment implements PaymentStrategy{
    @Override
    public void pay(int amount){
        System.out.println("paid " + amount + " using credit card");
    }
}
