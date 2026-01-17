package service;
import model.User;
import util.InputUtil;
public class AuthService {
    private User user;
    public AuthService() {
        user = new User("admin", "1234");
    }
    public boolean isLoggedIn() {
        return user.isLoggedIn();
    }
    public void login() {
        if (user.isLoggedIn()) {
            System.out.println(" Already logged in!");
            return;
        }
        String username = InputUtil.getString("Enter username: ");
        String password = InputUtil.getString("Enter password: ");
        if (user.getUsername().equals(username) && user.checkPassword(password)) {
            user.setLoggedIn(true);
           System.out.println("Login successful!");
        } else {
           System.out.println("Invalid credentials!");
        }
    }
    public void updateProfile() {
        if (!user.isLoggedIn()) {
            System.out.println("Please login first!");
            return;
        }
        String newUsername = InputUtil.getString("Enter new username: ");
        String newPassword = InputUtil.getString("Enter new password: ");
        user.setUsername(newUsername);
        user.setPassword(newPassword);
        System.out.println("✅ Profile updated successfully!");
    }
    public void logout() {
        if (!user.isLoggedIn()) {
            System.out.println("You are not logged in!");
            return;
        }
        user.setLoggedIn(false);
        System.out.println("Logged out successfully!");
    }
}

