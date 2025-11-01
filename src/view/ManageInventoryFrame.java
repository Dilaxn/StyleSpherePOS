package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * ManageInventoryFrame - Update inventory and restock products
 */
public class ManageInventoryFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JTable tblInventory;
    private DefaultTableModel tableModel;
    private JTextField txtProductId, txtProductName, txtPrice, txtStock;
    private JButton btnUpdate;
    
    public ManageInventoryFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadInventory();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Manage Inventory - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Manage Inventory");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 300, 30);
        mainPanel.add(lblTitle);
        
        // Inventory Table
        JLabel lblInventory = new JLabel("Product Inventory:");
        lblInventory.setFont(new Font("Arial", Font.BOLD, 14));
        lblInventory.setBounds(30, 70, 200, 25);
        mainPanel.add(lblInventory);
        
        String[] columns = {"Product ID", "Name", "Category", "Price", "Stock", "Size", "Color"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblInventory = new JTable(tableModel);
        tblInventory.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedProduct();
            }
        });
        JScrollPane scrollPane = new JScrollPane(tblInventory);
        scrollPane.setBounds(30, 100, 940, 280);
        mainPanel.add(scrollPane);
        
        // Update Panel
        JPanel updatePanel = new JPanel();
        updatePanel.setLayout(null);
        updatePanel.setBorder(BorderFactory.createTitledBorder("Update Product"));
        updatePanel.setBounds(30, 400, 940, 150);
        
        JLabel lblProductId = new JLabel("Product ID:");
        lblProductId.setBounds(20, 30, 100, 25);
        updatePanel.add(lblProductId);
        
        txtProductId = new JTextField();
        txtProductId.setBounds(120, 30, 150, 30);
        txtProductId.setEditable(false);
        updatePanel.add(txtProductId);
        
        JLabel lblProductName = new JLabel("Product Name:");
        lblProductName.setBounds(300, 30, 100, 25);
        updatePanel.add(lblProductName);
        
        txtProductName = new JTextField();
        txtProductName.setBounds(410, 30, 250, 30);
        updatePanel.add(txtProductName);
        
        JLabel lblPrice = new JLabel("Price (£):");
        lblPrice.setBounds(20, 75, 100, 25);
        updatePanel.add(lblPrice);
        
        txtPrice = new JTextField();
        txtPrice.setBounds(120, 75, 150, 30);
        updatePanel.add(txtPrice);
        
        JLabel lblStock = new JLabel("Stock Quantity:");
        lblStock.setBounds(300, 75, 100, 25);
        updatePanel.add(lblStock);
        
        txtStock = new JTextField();
        txtStock.setBounds(410, 75, 150, 30);
        updatePanel.add(txtStock);
        
        btnUpdate = new JButton("Update Product");
        btnUpdate.setBounds(700, 50, 200, 40);
        btnUpdate.setBackground(new Color(52, 152, 219));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 14));
        btnUpdate.addActionListener(e -> updateProduct());
        updatePanel.add(btnUpdate);
        
        mainPanel.add(updatePanel);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(850, 560, 120, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
    }
    
    private void loadInventory() {
        tableModel.setRowCount(0);
        List<Product> products = dataStore.getAllProducts();
        
        for (Product product : products) {
            tableModel.addRow(new Object[]{
                product.getProductId(),
                product.getProductName(),
                product.getCategory(),
                String.format("%.2f", product.getPrice()),
                product.getStockQuantity(),
                product.getSize(),
                product.getColor()
            });
        }
    }
    
    private void loadSelectedProduct() {
        int selectedRow = tblInventory.getSelectedRow();
        if (selectedRow >= 0) {
            String productId = (String) tableModel.getValueAt(selectedRow, 0);
            Product product = dataStore.getProductById(productId);
            
            if (product != null) {
                txtProductId.setText(product.getProductId());
                txtProductName.setText(product.getProductName());
                txtPrice.setText(String.format("%.2f", product.getPrice()));
                txtStock.setText(String.valueOf(product.getStockQuantity()));
            }
        }
    }
    
    private void updateProduct() {
        String productId = txtProductId.getText().trim();
        if (productId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a product from the table.");
            return;
        }
        
        try {
            String name = txtProductName.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            
            if (name.isEmpty() || price <= 0 || stock < 0) {
                JOptionPane.showMessageDialog(this, "Please enter valid values.");
                return;
            }
            
            Product product = dataStore.getProductById(productId);
            if (product != null) {
                product.setProductName(name);
                product.setPrice(price);
                product.setStockQuantity(stock);
                dataStore.updateProduct(product);
                
                JOptionPane.showMessageDialog(this, "Product updated successfully!");
                loadInventory();
                clearFields();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for price and stock.");
        }
    }
    
    private void clearFields() {
        txtProductId.setText("");
        txtProductName.setText("");
        txtPrice.setText("");
        txtStock.setText("");
    }
}
