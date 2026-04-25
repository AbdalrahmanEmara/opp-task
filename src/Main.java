import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main entry point for the Chat System application.
 * Provides an interactive console menu for all operations.
 */
public class Main {

    private static ChatSystem chatSystem = new ChatSystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    Welcome to the OOP Chat System!");
        System.out.println("========================================");

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createUser();
                    break;
                case "2":
                    sendMessage();
                    break;
                case "3":
                    viewMessages();
                    break;
                case "4":
                    broadcastMessage();
                    break;
                case "5":
                    deleteMessage();
                    break;
                case "6":
                    running = false;
                    System.out.println("\nGoodbye! Thanks for using the Chat System.");
                    break;
                default:
                    System.out.println("\n[!] Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    /**
     * Prints the main menu options.
     */
    private static void printMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("               MAIN MENU");
        System.out.println("----------------------------------------");
        System.out.println("  1. Create User");
        System.out.println("  2. Send Message");
        System.out.println("  3. View Messages");
        System.out.println("  4. Broadcast Message (Admin Only)");
        System.out.println("  5. Delete Message");
        System.out.println("  6. Exit");
        System.out.println("----------------------------------------");
        System.out.print("Choose an option: ");
    }

    /**
     * Handles creating a new user (Regular or Admin).
     */
    private static void createUser() {
        System.out.print("\nEnter user name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("[!] Name cannot be empty.");
            return;
        }

        System.out.print("Select user type (1 = Regular, 2 = Admin): ");
        String type = scanner.nextLine().trim();

        User user;
        if (type.equals("2")) {
            user = new AdminUser(name);
        } else {
            user = new RegularUser(name);
        }

        if (chatSystem.addUser(user)) {
            System.out.println("[+] User created: " + user.displayInfo());
        } else {
            System.out.println("[!] A user with that name already exists.");
        }
    }

    /**
     * Handles sending a message between two users.
     */
    private static void sendMessage() {
        if (chatSystem.getUsers().size() < 2) {
            System.out.println("\n[!] You need at least 2 users to send a message.");
            return;
        }

        showUsers();

        System.out.print("Enter sender name: ");
        String sender = scanner.nextLine().trim();

        System.out.print("Enter receiver name: ");
        String receiver = scanner.nextLine().trim();

        if (sender.equalsIgnoreCase(receiver)) {
            System.out.println("[!] Sender and receiver cannot be the same.");
            return;
        }

        System.out.print("Enter message: ");
        String content = scanner.nextLine().trim();

        if (content.isEmpty()) {
            System.out.println("[!] Message cannot be empty.");
            return;
        }

        if (chatSystem.sendMessage(sender, receiver, content)) {
            System.out.println("[+] Message sent successfully!");
        } else {
            System.out.println("[!] Failed to send. Make sure both users exist.");
        }
    }

    /**
     * Handles viewing all messages received by a user.
     */
    private static void viewMessages() {
        if (chatSystem.getUsers().isEmpty()) {
            System.out.println("\n[!] No users exist yet.");
            return;
        }

        showUsers();

        System.out.print("Enter user name to view messages: ");
        String name = scanner.nextLine().trim();

        User user = chatSystem.findUser(name);
        if (user == null) {
            System.out.println("[!] User not found.");
            return;
        }

        ArrayList<Message> messages = chatSystem.getMessagesForUser(name);

        if (messages.isEmpty()) {
            System.out.println("\n" + user.getName() + " has no messages.");
        } else {
            System.out.println("\n" + user.getName() + " received:");
            for (Message msg : messages) {
                System.out.println(msg.display());
            }
        }
    }

    /**
     * Handles broadcasting a message from an admin to all users.
     */
    private static void broadcastMessage() {
        if (chatSystem.getUsers().size() < 2) {
            System.out.println("\n[!] You need at least 2 users to broadcast.");
            return;
        }

        showUsers();

        System.out.print("Enter admin name: ");
        String adminName = scanner.nextLine().trim();

        User admin = chatSystem.findUser(adminName);
        if (admin == null) {
            System.out.println("[!] User not found.");
            return;
        }

        if (!(admin instanceof AdminUser)) {
            System.out.println("[!] Only admin users can broadcast messages.");
            return;
        }

        System.out.print("Enter broadcast message: ");
        String content = scanner.nextLine().trim();

        if (content.isEmpty()) {
            System.out.println("[!] Message cannot be empty.");
            return;
        }

        if (chatSystem.broadcastMessage(adminName, content)) {
            System.out.println("[+] Broadcast sent to all users!");
        } else {
            System.out.println("[!] Broadcast failed.");
        }
    }

    /**
     * Handles deleting a message by its ID.
     */
    private static void deleteMessage() {
        System.out.print("\nEnter the message ID to delete: ");
        String input = scanner.nextLine().trim();

        try {
            int id = Integer.parseInt(input);
            if (chatSystem.deleteMessage(id)) {
                System.out.println("[+] Message deleted successfully.");
            } else {
                System.out.println("[!] No message found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid ID. Please enter a number.");
        }
    }

    /**
     * Displays all registered users.
     */
    private static void showUsers() {
        System.out.println("\nRegistered users:");
        for (User user : chatSystem.getUsers()) {
            System.out.println("  - " + user.displayInfo());
        }
        System.out.println();
    }
}
