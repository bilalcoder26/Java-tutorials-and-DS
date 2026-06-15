package concepts.InterviewQuestion.codingQuestion.DesignPattern.FactoryPattern;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class NotificationFactoryAdvance {
    private static final Map<String, Supplier<Notification>> registry = new HashMap<>();

    static {
        registry.put("EMAIL", EmailNotification::new);
        registry.put("SMS", SMSNotification::new);
    }
    public static Notification createNotification(String type){
        Supplier<Notification> supplier = registry.get(type.toUpperCase());
        return (supplier != null) ? supplier.get() : null;
    }
}
