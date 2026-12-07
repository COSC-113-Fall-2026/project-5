
public abstract class User {
    protected String userId;
    protected String username;
    protected String password;
    protected String fullName;

    public User(String userId, String username, String password, String fullName) {
        
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public abstract void displayMenu();

    @Override
    public String toString() {
        return fullName + " (" + getClass().getSimpleName() + ")";
    }
}
