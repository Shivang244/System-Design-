package LLD.Head_First_Design_Patterns.Chapter_2.EventSubscriptionExample;

public class Client {
    public static void main(String[] args) {
        Editor editor = new Editor(); // Create the publisher
        editor.events.addSubscriber("open", new LogOpenListener("log.txt")); // Create and register subscribers
        editor.events.addSubscriber("save", new EmailNotificationListener("admin@example.com"));
    
        try {
            editor.openFile("test.txt"); // Change state, which triggers notifications
            editor.saveFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
