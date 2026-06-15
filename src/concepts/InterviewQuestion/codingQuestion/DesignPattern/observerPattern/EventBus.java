package concepts.InterviewQuestion.codingQuestion.DesignPattern.observerPattern;

import java.util.ArrayList;
import java.util.List;

public class EventBus {
    //list of observers
    private List<EventListener> listeners = new ArrayList<>();

    //Register listeners
    public void register(EventListener listener){
        listeners.add(listener);
    }

    //Notify all listeners
    public void notifyListeners(UserRegisteredEvent event){
        for(EventListener listener : listeners){
            listener.update(event);
        }
    }
}
