package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * ProcessSaleFrame - Handles customer sales transactions
 */
public class ProcessSaleFrame extends JFrame {
    private User currentUser;
    private Transaction currentTransaction;
    private DataStore dataStore;
    
    private JComboBox<Product> cmbProducts;
    private JSpinner spnQuantity;
    private JButton btnAddToCart, btnRemoveItem, btnCompleteSale, btnCancel;
    private JTable tblCart;
    private DefaultTableModel cartModel;
    private JLabel lblSubtotal, lblDiscount, lblTotal;
    private JComboBox<String> cmbPaymentMethod;
    private JComboBox<Promotion> cmbPromotions;
    
    public ProcessSaleFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        initializeTransaction();
        loadProducts();
        loadPromotions();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Process Sale - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 700);
        setResizable(false);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Process Sale");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 200, 30);
        mainPanel.add(lblTitle);
        
        // Product Selection Panel
        JPanel productPanel = new JPanel();
        productPanel.setLayout(null);
        productPanel.setBorder(BorderFactory.createTitledBorder("Product Selection"));
        productPanel.setBounds(30, 70, 840, 120);
        
        JLabel lblProduct = new JLabel("Select Product:");
        lblProduct.setBounds(20, 30, 100, 25);
        productPanel.add(lblProduct);
        
        cmbProducts = new JComboBox<>();
        cmbProducts.setBounds(130, 30, 400, 30);
        productPanel.add(cmbProducts);
        
        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(550, 30, 80, 25);
        productPanel.add(lblQuantity);
        
        spnQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        spnQuantity.setBounds(630, 30, 80, 30);
        productPanel.add(spnQuantity);
        
        btnAddToCart = new JButton("Add to Cart");
        btnAddToCart.setBounds(730, 28, 90, 34);
        btnAddToCart.setBackground(new Color(46, 204, 113));
        btnAddToCart.setForeground(Color.WHITE);
        btnAddToCart.setFocusPainted(false);
        btnAddToCart.addActionListener(e -> addToCart());
        productPanel.add(btnAddToCart);
        
        mainPanel.add(productPanel);
        
        // Cart Table
        JLabel lblCart = new JLabel("Shopping Cart:");
        lblCart.setFont(new Font("Arial", Font.BOLD, 14));
        lblCart.setBounds(30, 200, 150, 25);
        mainPanel.add(lblCart);
        
        String[] columns = {"Product ID", "Product Name", "Price", "Quantity", "Subtotal"};
        cartModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblCart = new JTable(cartModel);
        tblCart.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tblCart);
        scrollPane.setBounds(30, 230, 840, 200);
        mainPanel.add(scrollPane);
        
        btnRemoveItem = new JButton("Remove Selected Item");
        btnRemoveItem.setBounds(30, 440, 180, 30);
        btnRemoveItem.setBackground(new Color(231, 76, 60));
        btnRemoveItem.setForeground(Color.WHITE);
        btnRemoveItem.addActionListener(e -> removeSelectedItem());
        mainPanel.add(btnRemoveItem);
        
        // Payment and Promotion Panel
        JPanel paymentPanel = new JPanel();
        paymentPanel.setLayout(null);
        paymentPanel.setBorder(BorderFactory.createTitledBorder("Payment Details"));
        paymentPanel.setBounds(30, 480, 840, 120);
        
        JLabel lblPayment = new JLabel("Payment Method:");
        lblPayment.setBounds(20, 30, 120, 25);
        paymentPanel.add(lblPayment);
        
        cmbPaymentMethod = new JComboBox<>(new String[]{"Cash", "Card", "Digital Wallet"});
        cmbPaymentMethod.setBounds(150, 30, 200, 30);
        paymentPanel.add(cmbPayment Method);
        
        JLabel lblPromotion = new JLabel("Apply Promotion:");
        lblPromotion.setBounds(380, 30, 120, 25);
        paymentPanel.add(lblPromotion);
        
        cmbPromotions = new JComboBox<>();
        cmbPromotions.setBounds(510, 30, 300, 30);
        cmbPromotions.addActionListener(e -> applyPromotion());
        paymentPanel.add(cmbPromotions);
        
        lblSubtotal = new JLabel("Subtotal: £0.00");
        lblSubtotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblSubtotal.setBounds(20, 70, 200, 25);
        paymentPanel.add(lblSubtotal);
        
        lblDiscount = new JLabel("Discount: £0.00");
        lblDiscount.setFont(new Font("Arial", Font.PLAIN, 14));
        lblDiscount.setForeground(new Color(231, 76, 60));
        lblDiscount.setBounds(250, 70, 200, 25);
        paymentPanel.add(lblDiscount);
        
        lblTotal = new JLabel("Total: £0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotal.setForeground(new Color(46, 204, 113));
        lblTotal.setBounds(480, 70, 200, 25);
        paymentPanel.add(lblTotal);
        
        mainPanel.add(paymentPanel);
        
        // Action Buttons
        btnCompleteSale = new JButton("Complete Sale");
        btnCompleteSale.setBounds(670, 610, 200, 40);
        btnCompleteSale.setBackground(new Color(52, 152, 219));
        btnCompleteSale.setForeground(Color.WHITE);
        btnCompleteSale.setFont(new Font("Arial", Font.BOLD, 14));
        btnCompleteSale.addActionListener(e -> completeSale());
        mainPanel.add(btnCompleteSale);
        
        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(530, 610, 120, 40);
        btnCancel.addActionListener(e -> dispose());
        mainPanel.add(btnCancel);
        
        add(mainPanel);
    }
    
    private void initializeTransaction() {
        String transactionId = dataStore.generateTransactionId();
        currentTransaction = new Transaction(transactionId, currentUser.getUsername(), "Cash");
    }
    
    private void loadProducts() {
        cmbProducts.removeAllItems();
        List<Product> products = dataStore.getAllProducts();
        for (Product product : products) {
            if (product.isInStock()) {
                cmbProducts.addItem(product);
            }
        }
    }
    
    private void loadPromotions() {
        cmbPromotions.removeAllItems();
        cmbPromotions.addItem(null); // No promotion option
        List<Promotion> promotions = dataStore.getActivePromotions();
        for (Promotion promo : promotions) {
            cmbPromotions.addItem(promo);
        }
    }
    
    private void addToCart() {
        Product selectedProduct = (Product) cmbProducts.getSelectedItem();
        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(this, "Please select a product.");
            return;
        }
        
        int quantity = (Integer) spnQuantity.getValue();
        
        if (quantity > selectedProduct.getStockQuantity()) {
            JOptionPane.showMessageDialog(this, 
                "Insufficient stock. Available: " + selectedProduct.getStockQuantity());
            return;
        }
        
        currentTransaction.addItem(selectedProduct, quantity);
        updateCartDisplay();
        updateTotals();
    }
    
    private void updateCartDisplay() {
        cartModel.setRowCount(0);
        for (Transaction.TransactionItem item : currentTransaction.getItems()) {
            Product product = item.getProduct();
            cartModel.addRow(new Object[]{
                product.getProductId(),
                product.getProductName(),
                String.format("£%.2f", product.getPrice()),
                item.getQuantity(),
                String.format("£%.2f", item.getSubtotal())
            });
        }
    }
    
    private void removeSelectedItem() {
        int selectedRow = tblCart.getSelectedRow();
        if (selectedRow >= 0) {
            currentTransaction.getItems().remove(selectedRow);
            currentTransaction.calculateTotal();
            updateCartDisplay();
            updateTotals();
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item to remove.");
        }
    }
    
    private void applyPromotion() {
        Promotion selectedPromo = (Promotion) cmbPromotions.getSelectedItem();
        if (selectedPromo != null) {
            double discountAmount = selectedPromo.calculateDiscount(currentTransaction.getSubtotal());
            currentTransaction.applyDiscount(discountAmount);
        } else {
            currentTransaction.applyDiscount(0.0);
        }
        updateTotals();
    }
    
    private void updateTotals() {
        lblSubtotal.setText(String.format("Subtotal: £%.2f", currentTransaction.getSubtotal()));
        lblDiscount.setText(String.format("Discount: £%.2f", currentTransaction.getDiscount()));
        lblTotal.setText(String.format("Total: £%.2f", currentTransaction.getTotal()));
    }
    
    private void completeSale() {
        if (currentTransaction.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty. Add items first.");
            return;
        }
        
        currentTransaction.setPaymentMethod((String) cmbPaymentMethod.getSelectedItem());
        
        // Update stock quantities
        for (Transaction.TransactionItem item : currentTransaction.getItems()) {
            Product product = item.getProduct();
            product.reduceStock(item.getQuantity());
            dataStore.updateProduct(product);
        }
        
        // Save transaction
        dataStore.addTransaction(currentTransaction);
        
        // Show receipt
        showReceipt();
        
        JOptionPane.showMessageDialog(this, 
            "Sale completed successfully!\nTransaction ID: " + currentTransaction.getTransactionId());
        
        dispose();
    }
    
    private void showReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("========== RECEIPT ==========\n");
        receipt.append("StyleSphere Ltd.\n");
        receipt.append("Transaction ID: ").append(currentTransaction.getTransactionId()).append("\n");
        receipt.append("Date: ").append(currentTransaction.getFormattedDate()).append("\n");
        receipt.append("Cashier: ").append(currentUser.getFullName()).append("\n");
        receipt.append("============================\n\n");
        
        for (Transaction.TransactionItem item : currentTransaction.getItems()) {
            Product p = item.getProduct();
            receipt.append(String.format("%s x%d\n", p.getProductName(), item.getQuantity()));
            receipt.append(String.format("  £%.2f each = £%.2f\n", p.getPrice(), item.getSubtotal()));
        }
        
        receipt.append("\n============================\n");
        receipt.append(String.format("Subtotal: £%.2f\n", currentTransaction.getSubtotal()));
        receipt.append(String.format("Discount: £%.2f\n", currentTransaction.getDiscount()));
        receipt.append(String.format("TOTAL: £%.2f\n", currentTransaction.getTotal()));
        receipt.append(String.format("Payment: %s\n", currentTransaction.getPaymentMethod()));
        receipt.append("============================\n");
        receipt.append("Thank you for shopping!\n");
        
        JTextArea txtReceipt = new JTextArea(receipt.toString());
        txtReceipt.setEditable(false);
        txtReceipt.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JOptionPane.showMessageDialog(this, new JScrollPane(txtReceipt), 
            "Receipt", JOptionPane.PLAIN_MESSAGE);
    }
}
