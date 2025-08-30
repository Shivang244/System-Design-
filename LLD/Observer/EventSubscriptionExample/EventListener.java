package LLD.Head_First_Design_Patterns.Chapter_2.EventSubscriptionExample;

import java.io.File;

public interface EventListener {
    public void update(String eventType, File file);
}
