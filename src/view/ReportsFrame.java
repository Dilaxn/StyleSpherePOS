package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * ReportsFrame - View sales reports and analytics
 */
public class ReportsFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JLabel lblTotalSales, lblTotalTransactions, lblAverageSale;
    private JTable tblReports;
    private DefaultTableModel tableModel;
    
    public ReportsFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadReports();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Sales Reports - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Sales Reports & Analytics");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 400, 30);
        mainPanel.add(lblTitle);
        
        // Statistics Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(1, 3, 20, 0));
        statsPanel.setBounds(30, 70, 840, 100);
        
        // Total Sales Card
        JPanel salesCard = createStatCard("Total Sales Today", "£0.00", new Color(46, 204, 113));
        lblTotalSales = (JLabel) salesCard.getComponent(1);
        statsPanel.add(salesCard);
        
        // Total Transactions Card
        JPanel transCard = createStatCard("Transactions Today", "0", new Color(52, 152, 219));
        lblTotalTransactions = (JLabel) transCard.getComponent(1);
        statsPanel.add(transCard);
        
        // Average Sale Card
        JPanel avgCard = createStatCard("Average Sale", "£0.00", new Color(155, 89, 182));
        lblAverageSale = (JLabel) avgCard.getComponent(1);
        statsPanel.add(avgCard);
        
        mainPanel.add(statsPanel);
        
        // Transactions Table
        JLabel lblTransactions = new JLabel("Recent Transactions:");
        lblTransactions.setFont(new Font("Arial", Font.BOLD, 14));
        lblTransactions.setBounds(30, 190, 200, 25);
        mainPanel.add(lblTransactions);
        
        String[] columns = {"Transaction ID", "Date/Time", "Cashier", "Items", "Total", "Payment", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblReports = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblReports);
        scrollPane.setBounds(30, 220, 840, 290);
        mainPanel.add(scrollPane);
        
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(620, 520, 120, 35);
        btnRefresh.setBackground(new Color(52, 152, 219));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> loadReports());
        mainPanel.add(btnRefresh);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(750, 520, 120, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        
        JLabel lblValue = new JLabel(value, SwingConstants.CENTER);
        lblValue.setFont(new Font("Arial", Font.BOLD, 28));
        lblValue.setForeground(Color.WHITE);
        lblValue.setBorder(BorderFactory.createEmptyBorder(5, 10, 15, 10));
        
        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        
        return card;
    }
    
    private void loadReports() {
        // Calculate statistics
        double totalSales = dataStore.getTotalSalesToday();
        int totalTransactions = dataStore.getTotalTransactionsToday();
        double averageSale = totalTransactions > 0 ? totalSales / totalTransactions : 0.0;
        
        lblTotalSales.setText(String.format("£%.2f", totalSales));
        lblTotalTransactions.setText(String.valueOf(totalTransactions));
        lblAverageSale.setText(String.format("£%.2f", averageSale));
        
        // Load transactions
        tableModel.setRowCount(0);
        List<Transaction> transactions = dataStore.getAllTransactions();
        
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction txn = transactions.get(i);
            tableModel.addRow(new Object[]{
                txn.getTransactionId(),
                txn.getFormattedDate(),
                txn.getCashierUsername(),
                txn.getItems().size(),
                String.format("£%.2f", txn.getTotal()),
                txn.getPaymentMethod(),
                txn.getStatus()
            });
        }
    }
}
