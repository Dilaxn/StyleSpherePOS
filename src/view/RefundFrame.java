package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * RefundFrame - Process product refunds
 */
public class RefundFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JTextField txtTransactionId;
    private JButton btnSearch, btnProcessRefund;
    private JTable tblTransactions;
    private DefaultTableModel tableModel;
    private JTextArea txtTransactionDetails;
    
    public RefundFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadRecentTransactions();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Process Refund - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 700);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Process Refund");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 300, 30);
        mainPanel.add(lblTitle);
        
        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(null);
        searchPanel.setBorder(BorderFactory.createTitledBorder("Find Transaction"));
        searchPanel.setBounds(30, 70, 840, 80);
        
        JLabel lblTxnId = new JLabel("Transaction ID:");
        lblTxnId.setBounds(20, 30, 120, 25);
        searchPanel.add(lblTxnId);
        
        txtTransactionId = new JTextField();
        txtTransactionId.setBounds(140, 30, 300, 30);
        searchPanel.add(txtTransactionId);
        
        btnSearch = new JButton("Search");
        btnSearch.setBounds(460, 28, 100, 34);
        btnSearch.setBackground(new Color(52, 152, 219));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.addActionListener(e -> searchTransaction());
        searchPanel.add(btnSearch);
        
        mainPanel.add(searchPanel);
        
        // Recent Transactions Table
        JLabel lblRecent = new JLabel("Recent Transactions:");
        lblRecent.setFont(new Font("Arial", Font.BOLD, 14));
        lblRecent.setBounds(30, 160, 200, 25);
        mainPanel.add(lblRecent);
        
        String[] columns = {"Transaction ID", "Date", "Cashier", "Total", "Payment", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblTransactions = new JTable(tableModel);
        tblTransactions.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showTransactionDetails();
            }
        });
        JScrollPane scrollPane = new JScrollPane(tblTransactions);
        scrollPane.setBounds(30, 190, 840, 200);
        mainPanel.add(scrollPane);
        
        // Transaction Details
        JLabel lblDetails = new JLabel("Transaction Details:");
        lblDetails.setFont(new Font("Arial", Font.BOLD, 14));
        lblDetails.setBounds(30, 400, 200, 25);
        mainPanel.add(lblDetails);
        
        txtTransactionDetails = new JTextArea();
        txtTransactionDetails.setEditable(false);
        txtTransactionDetails.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane detailsScroll = new JScrollPane(txtTransactionDetails);
        detailsScroll.setBounds(30, 430, 840, 180);
        mainPanel.add(detailsScroll);
        
        // Action Buttons
        btnProcessRefund = new JButton("Process Refund");
        btnProcessRefund.setBounds(620, 620, 140, 35);
        btnProcessRefund.setBackground(new Color(230, 126, 34));
        btnProcessRefund.setForeground(Color.WHITE);
        btnProcessRefund.addActionListener(e -> processRefund());
        mainPanel.add(btnProcessRefund);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(770, 620, 100, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
    }
    
    private void loadRecentTransactions() {
        tableModel.setRowCount(0);
        List<Transaction> transactions = dataStore.getAllTransactions();
        
        // Show only the 10 most recent transactions
        int count = 0;
        for (int i = transactions.size() - 1; i >= 0 && count < 10; i--, count++) {
            Transaction txn = transactions.get(i);
            tableModel.addRow(new Object[]{
                txn.getTransactionId(),
                txn.getFormattedDate(),
                txn.getCashierUsername(),
                String.format("£%.2f", txn.getTotal()),
                txn.getPaymentMethod(),
                txn.getStatus()
            });
        }
    }
    
    private void searchTransaction() {
        String txnId = txtTransactionId.getText().trim();
        if (txnId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a transaction ID.");
            return;
        }
        
        List<Transaction> transactions = dataStore.getAllTransactions();
        Transaction found = null;
        
        for (Transaction txn : transactions) {
            if (txn.getTransactionId().equals(txnId)) {
                found = txn;
                break;
            }
        }
        
        if (found != null) {
            displayTransactionDetails(found);
        } else {
            JOptionPane.showMessageDialog(this, "Transaction not found.");
        }
    }
    
    private void showTransactionDetails() {
        int selectedRow = tblTransactions.getSelectedRow();
        if (selectedRow >= 0) {
            String txnId = (String) tableModel.getValueAt(selectedRow, 0);
            List<Transaction> transactions = dataStore.getAllTransactions();
            
            for (Transaction txn : transactions) {
                if (txn.getTransactionId().equals(txnId)) {
                    displayTransactionDetails(txn);
                    break;
                }
            }
        }
    }
    
    private void displayTransactionDetails(Transaction txn) {
        StringBuilder details = new StringBuilder();
        details.append("Transaction ID: ").append(txn.getTransactionId()).append("\n");
        details.append("Date: ").append(txn.getFormattedDate()).append("\n");
        details.append("Cashier: ").append(txn.getCashierUsername()).append("\n");
        details.append("Payment Method: ").append(txn.getPaymentMethod()).append("\n");
        details.append("Status: ").append(txn.getStatus()).append("\n\n");
        details.append("Items:\n");
        details.append("----------------------------------------\n");
        
        for (Transaction.TransactionItem item : txn.getItems()) {
            Product p = item.getProduct();
            details.append(String.format("%s x%d @ £%.2f = £%.2f\n", 
                p.getProductName(), item.getQuantity(), p.getPrice(), item.getSubtotal()));
        }
        
        details.append("----------------------------------------\n");
        details.append(String.format("Subtotal: £%.2f\n", txn.getSubtotal()));
        details.append(String.format("Discount: £%.2f\n", txn.getDiscount()));
        details.append(String.format("TOTAL: £%.2f\n", txn.getTotal()));
        
        txtTransactionDetails.setText(details.toString());
        txtTransactionId.setText(txn.getTransactionId());
    }
    
    private void processRefund() {
        String txnId = txtTransactionId.getText().trim();
        if (txnId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select or search for a transaction.");
            return;
        }
        
        List<Transaction> transactions = dataStore.getAllTransactions();
        Transaction found = null;
        
        for (Transaction txn : transactions) {
            if (txn.getTransactionId().equals(txnId)) {
                found = txn;
                break;
            }
        }
        
        if (found == null) {
            JOptionPane.showMessageDialog(this, "Transaction not found.");
            return;
        }
        
        if (found.getStatus().equals("Refunded")) {
            JOptionPane.showMessageDialog(this, "This transaction has already been refunded.");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            String.format("Process refund of £%.2f for transaction %s?", 
                found.getTotal(), found.getTransactionId()),
            "Confirm Refund",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Update transaction status
            found.setStatus("Refunded");
            
            // Return items to stock
            for (Transaction.TransactionItem item : found.getItems()) {
                Product product = item.getProduct();
                product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
                dataStore.updateProduct(product);
            }
            
            JOptionPane.showMessageDialog(this, 
                "Refund processed successfully!\nAmount: £" + String.format("%.2f", found.getTotal()));
            
            loadRecentTransactions();
            txtTransactionDetails.setText("");
            txtTransactionId.setText("");
        }
    }
}
