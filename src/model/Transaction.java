package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Transaction entity class representing sales transactions
 */
public class Transaction {
    private String transactionId;
    private LocalDateTime transactionDate;
    private String cashierUsername;
    private List<TransactionItem> items;
    private double subtotal;
    private double discount;
    private double total;
    private String paymentMethod; // Cash, Card, Digital Wallet
    private String status; // Completed, Refunded
    
    // Constructor
    public Transaction(String transactionId, String cashierUsername, String paymentMethod) {
        this.transactionId = transactionId;
        this.transactionDate = LocalDateTime.now();
        this.cashierUsername = cashierUsername;
        this.paymentMethod = paymentMethod;
        this.items = new ArrayList<>();
        this.subtotal = 0.0;
        this.discount = 0.0;
        this.total = 0.0;
        this.status = "Completed";
    }
    
    // Add item to transaction
    public void addItem(Product product, int quantity) {
        TransactionItem item = new TransactionItem(product, quantity);
        items.add(item);
        calculateTotal();
    }
    
    // Calculate total
    public void calculateTotal() {
        subtotal = 0.0;
        for (TransactionItem item : items) {
            subtotal += item.getSubtotal();
        }
        total = subtotal - discount;
    }
    
    // Apply discount
    public void applyDiscount(double discountAmount) {
        this.discount = discountAmount;
        calculateTotal();
    }
    
    // Getters and Setters
    public String getTransactionId() {
        return transactionId;
    }
    
    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }
    
    public String getFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return transactionDate.format(formatter);
    }
    
    public String getCashierUsername() {
        return cashierUsername;
    }
    
    public List<TransactionItem> getItems() {
        return items;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public double getDiscount() {
        return discount;
    }
    
    public double getTotal() {
        return total;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    // Inner class for transaction items
    public static class TransactionItem {
        private Product product;
        private int quantity;
        private double subtotal;
        
        public TransactionItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
            this.subtotal = product.getPrice() * quantity;
        }
        
        public Product getProduct() {
            return product;
        }
        
        public int getQuantity() {
            return quantity;
        }
        
        public double getSubtotal() {
            return subtotal;
        }
        
        public void setQuantity(int quantity) {
            this.quantity = quantity;
            this.subtotal = product.getPrice() * quantity;
        }
    }
}
