package LLD.Head_First_Design_Patterns.Chapter_2.EventSubscriptionExample;

import java.io.File;

public class LogOpenListener implements EventListener { // Logs events to a file upon receiving notification
    private File log;
    public LogOpenListener (String fileName) {
        this.log = new File(fileName);
    }

    @Override
    public void update(String eventType, File file) {
        System.out.println("Save to log " + log + ": Someone has performed " + eventType + " operation with the file: " + file.getName());
    }
}
