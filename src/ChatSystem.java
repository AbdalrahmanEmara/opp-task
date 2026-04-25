import java.util.ArrayList;

/**
 * Manages all users and messages in the chat system.
 * This is the main controller class that handles business logic.
 */
public class ChatSystem {
    private ArrayList<User> users;
    private ArrayList<Message> messages;

    public ChatSystem() {
        users = new ArrayList<>();
        messages = new ArrayList<>();
    }

    // ======================== User Management ========================

    /**
     * Adds a new user to the system.
     * Returns false if a user with the same name already exists.
     */
    public boolean addUser(User user) {
        if (findUser(user.getName()) != null) {
            return false;
        }
        users.add(user);
        return true;
    }

    /**
     * Finds a user by name (case-insensitive).
     */
    public User findUser(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Returns the list of all users.
     */
    public ArrayList<User> getUsers() {
        return users;
    }

    // ======================== Message Management ========================

    /**
     * Sends a message from one user to another.
     * Both sender and receiver must exist in the system.
     */
    public boolean sendMessage(String senderName, String receiverName, String content) {
        User sender = findUser(senderName);
        User receiver = findUser(receiverName);

        if (sender == null || receiver == null) {
            return false;
        }

        Message message = new Message(sender.getName(), receiver.getName(), content);
        messages.add(message);
        return true;
    }

    /**
     * Broadcasts a message from an admin to all other users.
     * Only AdminUser can broadcast.
     */
    public boolean broadcastMessage(String senderName, String content) {
        User sender = findUser(senderName);

        if (sender == null || !(sender instanceof AdminUser)) {
            return false;
        }

        for (User user : users) {
            if (!user.getName().equalsIgnoreCase(senderName)) {
                Message message = new Message(sender.getName(), user.getName(), content);
                messages.add(message);
            }
        }
        return true;
    }

    /**
     * Returns all messages received by a specific user.
     */
    public ArrayList<Message> getMessagesForUser(String userName) {
        ArrayList<Message> result = new ArrayList<>();
        for (Message message : messages) {
            if (message.getReceiverName().equalsIgnoreCase(userName)) {
                result.add(message);
            }
        }
        return result;
    }

    /**
     * Deletes a message by its ID.
     * Returns true if the message was found and deleted.
     */
    public boolean deleteMessage(int messageId) {
        for (int i = 0; i < messages.size(); i++) {
            if (messages.get(i).getId() == messageId) {
                messages.remove(i);
                return true;
            }
        }
        return false;
    }
}
