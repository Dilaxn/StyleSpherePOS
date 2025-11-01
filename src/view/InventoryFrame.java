package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * InventoryFrame - View inventory and stock levels
 */
public class InventoryFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JTable tblInventory;
    private DefaultTableModel tableModel;
    private JLabel lblTotalItems, lblLowStock;
    
    public InventoryFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadInventory();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Inventory - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Inventory Management");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 300, 30);
        mainPanel.add(lblTitle);
        
        // Statistics Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(null);
        statsPanel.setBounds(30, 70, 840, 60);
        statsPanel.setBackground(new Color(236, 240, 241));
        statsPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        
        lblTotalItems = new JLabel("Total Items: 0");
        lblTotalItems.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotalItems.setBounds(30, 20, 200, 25);
        statsPanel.add(lblTotalItems);
        
        lblLowStock = new JLabel("Low Stock Items: 0");
        lblLowStock.setFont(new Font("Arial", Font.BOLD, 14));
        lblLowStock.setForeground(new Color(231, 76, 60));
        lblLowStock.setBounds(300, 20, 200, 25);
        statsPanel.add(lblLowStock);
        
        mainPanel.add(statsPanel);
        
        // Inventory Table
        String[] columns = {"Product ID", "Product Name", "Category", "Price", "Stock Qty", "Status", "Supplier"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblInventory = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblInventory);
        scrollPane.setBounds(30, 150, 840, 360);
        mainPanel.add(scrollPane);
        
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(620, 520, 120, 35);
        btnRefresh.setBackground(new Color(52, 152, 219));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> loadInventory());
        mainPanel.add(btnRefresh);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(750, 520, 120, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
    }
    
    private void loadInventory() {
        tableModel.setRowCount(0);
        List<Product> products = dataStore.getAllProducts();
        int lowStockCount = 0;
        
        for (Product product : products) {
            String status;
            if (product.getStockQuantity() == 0) {
                status = "Out of Stock";
            } else if (product.getStockQuantity() < 20) {
                status = "Low Stock";
                lowStockCount++;
            } else {
                status = "In Stock";
            }
            
            tableModel.addRow(new Object[]{
                product.getProductId(),
                product.getProductName(),
                product.getCategory(),
                String.format("£%.2f", product.getPrice()),
                product.getStockQuantity(),
                status,
                product.getSupplier()
            });
        }
        
        lblTotalItems.setText("Total Items: " + products.size());
        lblLowStock.setText("Low Stock Items: " + lowStockCount);
    }
}
