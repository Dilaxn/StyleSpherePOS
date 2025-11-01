package view;

import controller.DataStore;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * StaffManagementFrame - Manage staff records and schedules
 */
public class StaffManagementFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JTable tblStaff;
    private DefaultTableModel tableModel;
    private JTextField txtUserId, txtUsername, txtFullName, txtEmail;
    private JComboBox<String> cmbRole;
    private JPasswordField txtPassword;
    private JButton btnAddStaff;
    
    public StaffManagementFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadStaff();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Staff Management - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 650);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Staff Management");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 300, 30);
        mainPanel.add(lblTitle);
        
        // Staff Table
        JLabel lblStaff = new JLabel("Employee Records:");
        lblStaff.setFont(new Font("Arial", Font.BOLD, 14));
        lblStaff.setBounds(30, 70, 200, 25);
        mainPanel.add(lblStaff);
        
        String[] columns = {"User ID", "Username", "Full Name", "Role", "Email"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblStaff = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblStaff);
        scrollPane.setBounds(30, 100, 890, 280);
        mainPanel.add(scrollPane);
        
        // Add Staff Panel
        JPanel addPanel = new JPanel();
        addPanel.setLayout(null);
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Staff Member"));
        addPanel.setBounds(30, 400, 890, 180);
        
        JLabel lblUserId = new JLabel("User ID:");
        lblUserId.setBounds(20, 30, 80, 25);
        addPanel.add(lblUserId);
        
        txtUserId = new JTextField();
        txtUserId.setBounds(110, 30, 150, 30);
        addPanel.add(txtUserId);
        
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(280, 30, 80, 25);
        addPanel.add(lblUsername);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(370, 30, 150, 30);
        addPanel.add(txtUsername);
        
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(540, 30, 80, 25);
        addPanel.add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(630, 30, 150, 30);
        addPanel.add(txtPassword);
        
        JLabel lblFullName = new JLabel("Full Name:");
        lblFullName.setBounds(20, 75, 80, 25);
        addPanel.add(lblFullName);
        
        txtFullName = new JTextField();
        txtFullName.setBounds(110, 75, 200, 30);
        addPanel.add(txtFullName);
        
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(330, 75, 50, 25);
        addPanel.add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setBounds(390, 75, 250, 30);
        addPanel.add(txtEmail);
        
        JLabel lblRole = new JLabel("Role:");
        lblRole.setBounds(660, 75, 50, 25);
        addPanel.add(lblRole);
        
        cmbRole = new JComboBox<>(new String[]{"Cashier", "SalesAssociate", "Manager"});
        cmbRole.setBounds(710, 75, 150, 30);
        addPanel.add(cmbRole);
        
        btnAddStaff = new JButton("Add Staff Member");
        btnAddStaff.setBounds(650, 120, 220, 40);
        btnAddStaff.setBackground(new Color(46, 204, 113));
        btnAddStaff.setForeground(Color.WHITE);
        btnAddStaff.setFont(new Font("Arial", Font.BOLD, 14));
        btnAddStaff.addActionListener(e -> addStaff());
        addPanel.add(btnAddStaff);
        
        mainPanel.add(addPanel);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(800, 590, 120, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
    }
    
    private void loadStaff() {
        tableModel.setRowCount(0);
        List<User> users = dataStore.getAllUsers();
        
        for (User user : users) {
            tableModel.addRow(new Object[]{
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getRole(),
                user.getEmail()
            });
        }
    }
    
    private void addStaff() {
        try {
            String userId = txtUserId.getText().trim();
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();
            String fullName = txtFullName.getText().trim();
            String email = txtEmail.getText().trim();
            String role = (String) cmbRole.getSelectedItem();
            
            if (userId.isEmpty() || username.isEmpty() || password.isEmpty() || 
                fullName.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }
            
            // Check if user ID or username already exists
            List<User> users = dataStore.getAllUsers();
            for (User u : users) {
                if (u.getUserId().equals(userId)) {
                    JOptionPane.showMessageDialog(this, "User ID already exists.");
                    return;
                }
                if (u.getUsername().equals(username)) {
                    JOptionPane.showMessageDialog(this, "Username already exists.");
                    return;
                }
            }
            
            User newUser = new User(userId, username, password, role, fullName, email);
            dataStore.addUser(newUser);
            
            JOptionPane.showMessageDialog(this, "Staff member added successfully!");
            loadStaff();
            clearFields();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding staff member: " + ex.getMessage());
        }
    }
    
    private void clearFields() {
        txtUserId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtFullName.setText("");
        txtEmail.setText("");
        cmbRole.setSelectedIndex(0);
    }
}
