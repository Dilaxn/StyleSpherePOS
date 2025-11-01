package model;

/**
 * User entity class representing system users
 * Demonstrates encapsulation principle
 */
public class User {
    private String userId;
    private String username;
    private String password;
    private String role; // Cashier, SalesAssociate, Manager
    private String fullName;
    private String email;
    
    // Constructor
    public User(String userId, String username, String password, String role, String fullName, String email) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.fullName = fullName;
        this.email = email;
    }
    
    // Getters and Setters (Encapsulation)
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return fullName + " (" + role + ")";
    }
}
