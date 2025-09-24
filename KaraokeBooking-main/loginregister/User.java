
public class User {
    private final String username;       
    private final String password;
    private final String phoneNumber;

    // Constructors
    public User(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;

    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getPhoneNumber() { return phoneNumber; }


}