package concepts.InterviewQuestion.codingQuestion.DesignPattern.StrategyPattern;

public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        //PAY using credit card
       context.setPaymentStrategy(new CreditCardPayment());
       context.pay(1000);
       //switch to paypal
        context.setPaymentStrategy(new PayPalSystem());
        context.pay(2000);

        //switch to Bitcoin
        context.setPaymentStrategy(new BitcoinPayment());
        context.pay(3000);
    }
}
