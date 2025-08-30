package LLD.Head_First_Design_Patterns.Chapter_2.EventSubscriptionExample;

import java.io.File;

public class Editor { // Concrete publisher, tracked by other objects
    public EventManager events;
    private File file;
    
    public Editor() {
        this.events = new EventManager("open", "save");
    }

    public void openFile(String filePath) { // set state method
        this.file = new File(filePath);
        events.notify();
    }
     
    public void saveFile() throws Exception {
        if (this.file != null) {
            events.notify("save", this.file);
        } else {
            throw new Exception("Please open a file first.");
        }
    }
    
}
