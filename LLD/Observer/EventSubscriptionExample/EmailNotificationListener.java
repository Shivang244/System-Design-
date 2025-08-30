package LLD.Head_First_Design_Patterns.Chapter_2.EventSubscriptionExample;

import java.io.File;

public class EmailNotificationListener implements EventListener { // Sends emails upon receiving notification
    private String email;
    public EmailNotificationListener (String email) {
        this.email = email;
    }
    @Override
    public void update(String eventType, File file) {
        System.out.println("Email to " + email + ": Someone has performed " + eventType + " operation with the file: " + file.getName());
    }

    
}
