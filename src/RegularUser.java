/**
 * Represents a regular user in the chat system.
 * Regular users can send messages to individual users.
 */
public class RegularUser extends User {

    public RegularUser(String name) {
        super(name, "Regular");
    }

    @Override
    public String displayInfo() {
        return "[Regular] " + getName();
    }
}
