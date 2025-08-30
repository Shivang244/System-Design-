package LLD.Head_First_Design_Patterns.Chapter_2.EventSubscriptionExample;

import java.io.File;
import java.util.*;

public class EventManager { // Basic Publisher
    Map<String, List<EventListener>> listeners = new HashMap<> ();
    public EventManager(String ... operations) {
        for(String operation: operations) {
            listeners.put(operation, new ArrayList<>());
        }
    }    

    public void addSubscriber(String eventType, EventListener listener) {
        List<EventListener> listeners = this.listeners.get(eventType);
        listeners.add(listener); 
    }

    public void removeSubscriber(String eventType, EventListener listener) {
        List<EventListener> listeners = this.listeners.get(eventType);
        listeners.remove(listener); 
    }

    public void notify(String eventType, File file) { // notify all listeners for a specific event
        List<EventListener> listeners = this.listeners.get(eventType);
        for (EventListener listener : listeners) {
            listener.update(eventType, file);
        }
    }
    
}
