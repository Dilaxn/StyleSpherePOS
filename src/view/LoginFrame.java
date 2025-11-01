package view;

import controller.DataStore;
import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * LoginFrame - Boundary class for user authentication
 */
public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblTitle, lblUsername, lblPassword, lblInfo;
    
    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null); // Center the frame
    }
    
    private void initComponents() {
        setTitle("StyleSphere POS - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 400);
        setResizable(false);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(45, 52, 54));
        
        // Title Label
        lblTitle = new JLabel("StyleSphere POS System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(80, 30, 300, 35);
        mainPanel.add(lblTitle);
        
        // Subtitle
        JLabel lblSubtitle = new JLabel("Point of Sale Management");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(220, 220, 220));
        lblSubtitle.setBounds(130, 65, 200, 20);
        mainPanel.add(lblSubtitle);
        
        // Login Panel
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBounds(50, 110, 340, 200);
        loginPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        
        // Username
        lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        lblUsername.setBounds(30, 30, 100, 25);
        loginPanel.add(lblUsername);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(30, 55, 280, 30);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        loginPanel.add(txtUsername);
        
        // Password
        lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        lblPassword.setBounds(30, 95, 100, 25);
        loginPanel.add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(30, 120, 280, 30);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        loginPanel.add(txtPassword);
        
        // Login Button
        btnLogin = new JButton("Login");
        btnLogin.setBounds(30, 160, 280, 35);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(this::btnLoginActionPerformed);
        loginPanel.add(btnLogin);
        
        mainPanel.add(loginPanel);
        
        // Info Label
        lblInfo = new JLabel("<html><center>Demo Credentials:<br>" +
                           "cashier/123 | sales/123 | manager/123</center></html>");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        lblInfo.setForeground(new Color(200, 200, 200));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        lblInfo.setBounds(50, 320, 340, 40);
        mainPanel.add(lblInfo);
        
        add(mainPanel);
        
        // Enter key support
        txtPassword.addActionListener(e -> btnLoginActionPerformed(e));
    }
    
    private void btnLoginActionPerformed(ActionEvent evt) {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both username and password.", 
                "Login Error", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Authenticate user through DataStore
        DataStore dataStore = DataStore.getInstance();
        User user = dataStore.authenticateUser(username, password);
        
        if (user != null) {
            JOptionPane.showMessageDialog(this, 
                "Welcome, " + user.getFullName() + "!\nRole: " + user.getRole(), 
                "Login Successful", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Open dashboard based on role
            openDashboard(user);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Invalid username or password.\nPlease try again.", 
                "Login Failed", 
                JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtUsername.requestFocus();
        }
    }
    
    private void openDashboard(User user) {
        DashboardFrame dashboard = new DashboardFrame(user);
        dashboard.setVisible(true);
    }
}
