/**
 * Represents an admin user in the chat system.
 * Admins can broadcast messages to all users at once.
 */
public class AdminUser extends User {

    public AdminUser(String name) {
        super(name, "Admin");
    }

    @Override
    public String displayInfo() {
        return "[Admin] " + getName();
    }
}
