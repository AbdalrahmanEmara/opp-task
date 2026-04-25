/**
 * Represents a message sent between users in the chat system.
 * Uses encapsulation with private fields and public getters.
 */
public class Message {
    private String senderName;
    private String receiverName;
    private String content;
    private int id;

    private static int idCounter = 0;

    public Message(String senderName, String receiverName, String content) {
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.content = content;
        this.id = ++idCounter;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public String getContent() {
        return content;
    }

    public int getId() {
        return id;
    }

    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Returns a formatted string showing the message details.
     */
    public String display() {
        return "  [ID: " + id + "] From " + senderName + ": " + content;
    }
}
