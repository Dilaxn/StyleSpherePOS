package view;

import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * DashboardFrame - Main menu with role-based access control
 */
public class DashboardFrame extends JFrame {
    private User currentUser;
    private JLabel lblWelcome, lblRole;
    private JPanel menuPanel;
    
    public DashboardFrame(User user) {
        this.currentUser = user;
        initComponents();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("StyleSphere POS - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setResizable(false);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(236, 240, 241));
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(null);
        headerPanel.setPreferredSize(new Dimension(800, 100));
        headerPanel.setBackground(new Color(52, 73, 94));
        
        lblWelcome = new JLabel("Welcome, " + currentUser.getFullName());
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setBounds(30, 20, 400, 30);
        headerPanel.add(lblWelcome);
        
        lblRole = new JLabel("Role: " + currentUser.getRole());
        lblRole.setFont(new Font("Arial", Font.PLAIN, 14));
        lblRole.setForeground(new Color(189, 195, 199));
        lblRole.setBounds(30, 50, 200, 25);
        headerPanel.add(lblRole);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(670, 35, 100, 35);
        btnLogout.setBackground(new Color(231, 76, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 12));
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> logout());
        headerPanel.add(btnLogout);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu Panel
        menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(0, 2, 20, 20));
        menuPanel.setBackground(new Color(236, 240, 241));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Add menu buttons based on role
        createMenuButtons();
        
        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setBorder(null);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private void createMenuButtons() {
        String role = currentUser.getRole();
        
        // All roles can access these
        if (role.equals("Cashier") || role.equals("SalesAssociate") || role.equals("Manager")) {
            addMenuButton("Process Sale", "Process customer transactions", 
                         new Color(46, 204, 113), e -> openProcessSale());
        }
        
        if (role.equals("Cashier") || role.equals("Manager")) {
            addMenuButton("Refund", "Process product refunds", 
                         new Color(230, 126, 34), e -> openRefund());
        }
        
        if (role.equals("SalesAssociate") || role.equals("Manager")) {
            addMenuButton("Product Search", "Search product availability", 
                         new Color(52, 152, 219), e -> openProductSearch());
            
            addMenuButton("Check Inventory", "View stock levels", 
                         new Color(155, 89, 182), e -> openInventory());
        }
        
        // Manager only features
        if (role.equals("Manager")) {
            addMenuButton("Sales Reports", "View sales analytics", 
                         new Color(26, 188, 156), e -> openReports());
            
            addMenuButton("Manage Inventory", "Update stock and products", 
                         new Color(231, 76, 60), e -> openManageInventory());
            
            addMenuButton("Staff Management", "Manage employee records", 
                         new Color(52, 73, 94), e -> openStaffManagement());
            
            addMenuButton("Promotions", "Manage discount campaigns", 
                         new Color(241, 196, 15), e -> openPromotions());
        }
    }
    
    private void addMenuButton(String title, String description, Color color, java.awt.event.ActionListener action) {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BorderLayout());
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        buttonPanel.setPreferredSize(new Dimension(300, 100));
        
        JButton button = new JButton("<html><b>" + title + "</b><br><small>" + description + "</small></html>");
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(300, 100));
        button.addActionListener(action);
        
        buttonPanel.add(button, BorderLayout.CENTER);
        menuPanel.add(buttonPanel);
    }
    
    private void openProcessSale() {
        ProcessSaleFrame processSale = new ProcessSaleFrame(currentUser);
        processSale.setVisible(true);
    }
    
    private void openRefund() {
        RefundFrame refund = new RefundFrame(currentUser);
        refund.setVisible(true);
    }
    
    private void openProductSearch() {
        ProductSearchFrame search = new ProductSearchFrame(currentUser);
        search.setVisible(true);
    }
    
    private void openInventory() {
        InventoryFrame inventory = new InventoryFrame(currentUser);
        inventory.setVisible(true);
    }
    
    private void openReports() {
        ReportsFrame reports = new ReportsFrame(currentUser);
        reports.setVisible(true);
    }
    
    private void openManageInventory() {
        ManageInventoryFrame manage = new ManageInventoryFrame(currentUser);
        manage.setVisible(true);
    }
    
    private void openStaffManagement() {
        StaffManagementFrame staff = new StaffManagementFrame(currentUser);
        staff.setVisible(true);
    }
    
    private void openPromotions() {
        PromotionsFrame promotions = new PromotionsFrame(currentUser);
        promotions.setVisible(true);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Confirm Logout", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }
}
