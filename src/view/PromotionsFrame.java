package view;

import controller.DataStore;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * PromotionsFrame - Manage promotional campaigns and discounts
 */
public class PromotionsFrame extends JFrame {
    private User currentUser;
    private DataStore dataStore;
    
    private JTable tblPromotions;
    private DefaultTableModel tableModel;
    private JTextField txtPromoId, txtPromoName, txtDescription, txtDiscount;
    private JComboBox<String> cmbCategory;
    private JButton btnAddPromotion;
    
    public PromotionsFrame(User user) {
        this.currentUser = user;
        this.dataStore = DataStore.getInstance();
        initComponents();
        loadPromotions();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Promotions Management - StyleSphere POS");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 650);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel lblTitle = new JLabel("Promotions Management");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(30, 20, 400, 30);
        mainPanel.add(lblTitle);
        
        // Active Promotions Label
        JLabel lblActive = new JLabel("Active Promotions:");
        lblActive.setFont(new Font("Arial", Font.BOLD, 14));
        lblActive.setBounds(30, 70, 200, 25);
        mainPanel.add(lblActive);
        
        // Promotions Table
        String[] columns = {"Promo ID", "Name", "Description", "Discount %", "Category", "Start Date", "End Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPromotions = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblPromotions);
        scrollPane.setBounds(30, 100, 890, 280);
        mainPanel.add(scrollPane);
        
        // Add Promotion Panel
        JPanel addPanel = new JPanel();
        addPanel.setLayout(null);
        addPanel.setBorder(BorderFactory.createTitledBorder("Create New Promotion"));
        addPanel.setBounds(30, 400, 890, 180);
        
        JLabel lblPromoId = new JLabel("Promo ID:");
        lblPromoId.setBounds(20, 30, 80, 25);
        addPanel.add(lblPromoId);
        
        txtPromoId = new JTextField();
        txtPromoId.setBounds(110, 30, 120, 30);
        addPanel.add(txtPromoId);
        
        JLabel lblPromoName = new JLabel("Name:");
        lblPromoName.setBounds(250, 30, 60, 25);
        addPanel.add(lblPromoName);
        
        txtPromoName = new JTextField();
        txtPromoName.setBounds(320, 30, 250, 30);
        addPanel.add(txtPromoName);
        
        JLabel lblDiscount = new JLabel("Discount %:");
        lblDiscount.setBounds(590, 30, 80, 25);
        addPanel.add(lblDiscount);
        
        txtDiscount = new JTextField();
        txtDiscount.setBounds(680, 30, 100, 30);
        addPanel.add(txtDiscount);
        
        JLabel lblDescription = new JLabel("Description:");
        lblDescription.setBounds(20, 75, 80, 25);
        addPanel.add(lblDescription);
        
        txtDescription = new JTextField();
        txtDescription.setBounds(110, 75, 460, 30);
        addPanel.add(txtDescription);
        
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(590, 75, 80, 25);
        addPanel.add(lblCategory);
        
        cmbCategory = new JComboBox<>(new String[]{"All", "Apparel", "Footwear", "Accessories"});
        cmbCategory.setBounds(680, 75, 150, 30);
        addPanel.add(cmbCategory);
        
        JLabel lblNote = new JLabel("Note: Promotion will be active for 30 days from creation");
        lblNote.setFont(new Font("Arial", Font.ITALIC, 11));
        lblNote.setForeground(Color.GRAY);
        lblNote.setBounds(20, 115, 400, 20);
        addPanel.add(lblNote);
        
        btnAddPromotion = new JButton("Create Promotion");
        btnAddPromotion.setBounds(650, 120, 220, 40);
        btnAddPromotion.setBackground(new Color(241, 196, 15));
        btnAddPromotion.setForeground(Color.WHITE);
        btnAddPromotion.setFont(new Font("Arial", Font.BOLD, 14));
        btnAddPromotion.addActionListener(e -> addPromotion());
        addPanel.add(btnAddPromotion);
        
        mainPanel.add(addPanel);
        
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(800, 590, 120, 35);
        btnClose.addActionListener(e -> dispose());
        mainPanel.add(btnClose);
        
        add(mainPanel);
    }
    
    private void loadPromotions() {
        tableModel.setRowCount(0);
        List<Promotion> promotions = dataStore.getAllPromotions();
        
        for (Promotion promo : promotions) {
            String status = promo.isCurrentlyValid() ? "Active" : "Inactive";
            tableModel.addRow(new Object[]{
                promo.getPromotionId(),
                promo.getPromotionName(),
                promo.getDescription(),
                String.format("%.1f%%", promo.getDiscountPercentage()),
                promo.getApplicableCategory(),
                promo.getStartDate().toString(),
                promo.getEndDate().toString(),
                status
            });
        }
    }
    
    private void addPromotion() {
        try {
            String promoId = txtPromoId.getText().trim();
            String name = txtPromoName.getText().trim();
            String description = txtDescription.getText().trim();
            String discountText = txtDiscount.getText().trim();
            String category = (String) cmbCategory.getSelectedItem();
            
            if (promoId.isEmpty() || name.isEmpty() || description.isEmpty() || discountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }
            
            double discount = Double.parseDouble(discountText);
            if (discount <= 0 || discount > 100) {
                JOptionPane.showMessageDialog(this, "Discount must be between 0 and 100.");
                return;
            }
            
            // Check if promo ID already exists
            List<Promotion> promotions = dataStore.getAllPromotions();
            for (Promotion p : promotions) {
                if (p.getPromotionId().equals(promoId)) {
                    JOptionPane.showMessageDialog(this, "Promotion ID already exists.");
                    return;
                }
            }
            
            LocalDate startDate = LocalDate.now();
            LocalDate endDate = startDate.plusDays(30);
            
            Promotion newPromo = new Promotion(promoId, name, description, discount, 
                                              startDate, endDate, category);
            dataStore.addPromotion(newPromo);
            
            JOptionPane.showMessageDialog(this, 
                String.format("Promotion '%s' created successfully!\nValid from %s to %s", 
                             name, startDate, endDate));
            
            loadPromotions();
            clearFields();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid discount percentage.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error creating promotion: " + ex.getMessage());
        }
    }
    
    private void clearFields() {
        txtPromoId.setText("");
        txtPromoName.setText("");
        txtDescription.setText("");
        txtDiscount.setText("");
        cmbCategory.setSelectedIndex(0);
    }
}
