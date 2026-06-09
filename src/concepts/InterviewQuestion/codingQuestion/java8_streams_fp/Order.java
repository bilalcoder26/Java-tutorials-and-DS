package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.List;
import java.util.stream.Collectors;
// **FlatMap:** Given a list of `Orders`, where each order has a list of `LineItems`,
//    extract a unique list of all product names sold.

public class Order {
    private List<LineItem> lineItems;
    public Order(List<LineItem> lineItems){
        this.lineItems = lineItems;
    }
    public List<LineItem> getLineItems(){
        return lineItems;
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(List.of(
                        new LineItem("Laptop"),
                        new LineItem("Mouse")
                )),
                new Order(List.of(
                        new LineItem("Keyboard"),
                        new LineItem("Mouse")
                )),
                new Order(List.of(
                        new LineItem("Laptop"),
                        new LineItem("Monitor")
                ))
        );

        List<String> result = orders.stream()
                .flatMap(order -> order.getLineItems().stream())
                .map(lineItem -> lineItem.getProductName())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result);
    }


}
