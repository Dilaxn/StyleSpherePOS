package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * ProductSearchFrame - Search and view product information
 */
public class ProductSearchFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JTextField txtSearch;
    private JButton btnSearch, btnClear;
    private JTable tblProducts;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbCategory;
    
    public ProductSearchFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadAllProducts();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Product Search - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Product Search");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 300, 30);
        mainPanel.add(lblTitle);
        
        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(null);
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Criteria"));
        searchPanel.setBounds(30, 70, 840, 100);
        
        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setBounds(20, 30, 80, 25);
        searchPanel.add(lblSearch);
        
        txtSearch = new JTextField();
        txtSearch.setBounds(100, 30, 300, 30);
        searchPanel.add(txtSearch);
        
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(420, 30, 80, 25);
        searchPanel.add(lblCategory);
        
        cmbCategory = new JComboBox<>(new String[]{"All", "Apparel", "Footwear", "Accessories"});
        cmbCategory.setBounds(510, 30, 150, 30);
        searchPanel.add(cmbCategory);
        
        btnSearch = new JButton("Search");
        btnSearch.setBounds(680, 28, 100, 34);
        btnSearch.setBackground(new Color(52, 152, 219));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.addActionListener(e -> searchProducts());
        searchPanel.add(btnSearch);
        
        btnClear = new JButton("Clear");
        btnClear.setBounds(680, 63, 100, 30);
        btnClear.addActionListener(e -> {
            txtSearch.setText("");
            cmbCategory.setSelectedIndex(0);
            loadAllProducts();
        });
        searchPanel.add(btnClear);
        
        mainPanel.add(searchPanel);
        
        // Products Table
        String[] columns = {"Product ID", "Name", "Category", "Price", "Stock", "Size", "Color", "Supplier"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblProducts = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblProducts);
        scrollPane.setBounds(30, 190, 840, 330);
        mainPanel.add(scrollPane);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(750, 530, 120, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
        
        // Enter key support
        txtSearch.addActionListener(e -> searchProducts());
    }
    
    private void loadAllProducts() {
        tableModel.setRowCount(0);
        List<Product> products = dataStore.getAllProducts();
        for (Product product : products) {
            addProductToTable(product);
        }
    }
    
    private void searchProducts() {
        tableModel.setRowCount(0);
        String searchText = txtSearch.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        
        List<Product> products;
        
        if (!searchText.isEmpty()) {
            products = dataStore.searchProducts(searchText);
        } else if (!category.equals("All")) {
            products = dataStore.getProductsByCategory(category);
        } else {
            products = dataStore.getAllProducts();
        }
        
        // Filter by category if needed
        if (!category.equals("All") && !searchText.isEmpty()) {
            products.removeIf(p -> !p.getCategory().equals(category));
        }
        
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No products found.");
        } else {
            for (Product product : products) {
                addProductToTable(product);
            }
        }
    }
    
    private void addProductToTable(Product product) {
        String stockStatus = product.isInStock() ? 
            String.valueOf(product.getStockQuantity()) : 
            "Out of Stock";
        
        tableModel.addRow(new Object[]{
            product.getProductId(),
            product.getProductName(),
            product.getCategory(),
            String.format("£%.2f", product.getPrice()),
            stockStatus,
            product.getSize(),
            product.getColor(),
            product.getSupplier()
        });
    }
}
