/**
 * Abstract base class representing a user in the chat system.
 * Demonstrates encapsulation with private fields and public getters.
 */
public abstract class User {
    private String name;
    private String role;

    public User(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    /**
     * Returns a display string for the user.
     * Subclasses override this for different behavior (polymorphism).
     */
    public abstract String displayInfo();
}
