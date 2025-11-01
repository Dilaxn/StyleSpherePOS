package controller;

import model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DataStore - Central repository for all hardcoded data
 * Singleton pattern for global data access
 */
public class DataStore {
    private static DataStore instance;
    private List<User> users;
    private List<Product> products;
    private List<Transaction> transactions;
    private List<Promotion> promotions;
    private int transactionCounter;
    
    // Private constructor for Singleton
    private DataStore() {
        users = new ArrayList<>();
        products = new ArrayList<>();
        transactions = new ArrayList<>();
        promotions = new ArrayList<>();
        transactionCounter = 1000;
        initializeData();
    }
    
    // Get singleton instance
    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }
    
    // Initialize hardcoded data
    private void initializeData() {
        initializeUsers();
        initializeProducts();
        initializePromotions();
    }
    
    private void initializeUsers() {
        users.add(new User("U001", "cashier", "123", "Cashier", "John Smith", "john.smith@stylesphere.com"));
        users.add(new User("U002", "sales", "123", "SalesAssociate", "Emma Wilson", "emma.wilson@stylesphere.com"));
        users.add(new User("U003", "manager", "123", "Manager", "Sarah Johnson", "sarah.johnson@stylesphere.com"));
        users.add(new User("U004", "cashier2", "123", "Cashier", "Michael Brown", "michael.brown@stylesphere.com"));
        users.add(new User("U005", "sales2", "123", "SalesAssociate", "Lisa Taylor", "lisa.taylor@stylesphere.com"));
    }
    
    private void initializeProducts() {
        // Apparel
        products.add(new Product("P001", "Classic Cotton T-Shirt", "Apparel", 19.99, 150, "M", "Blue", "Fashion Europe Ltd"));
        products.add(new Product("P002", "Denim Jeans", "Apparel", 49.99, 80, "32", "Dark Blue", "Denim Masters UK"));
        products.add(new Product("P003", "Summer Dress", "Apparel", 39.99, 60, "S", "Floral", "Style Italia"));
        products.add(new Product("P004", "Leather Jacket", "Apparel", 129.99, 25, "L", "Black", "Premium Leather Co"));
        products.add(new Product("P005", "Wool Sweater", "Apparel", 54.99, 45, "M", "Grey", "Comfort Knits"));
        
        // Footwear
        products.add(new Product("P006", "Running Shoes", "Footwear", 79.99, 100, "UK 9", "White/Red", "SportGear EU"));
        products.add(new Product("P007", "Leather Boots", "Footwear", 99.99, 40, "UK 8", "Brown", "Premium Leather Co"));
        products.add(new Product("P008", "Canvas Sneakers", "Footwear", 44.99, 70, "UK 10", "Navy", "Casual Footwear Inc"));
        products.add(new Product("P009", "High Heels", "Footwear", 69.99, 35, "UK 6", "Black", "Elegant Steps"));
        products.add(new Product("P010", "Sandals", "Footwear", 29.99, 90, "UK 7", "Tan", "Summer Comfort"));
        
        // Accessories
        products.add(new Product("P011", "Leather Belt", "Accessories", 24.99, 120, "M", "Black", "Fashion Europe Ltd"));
        products.add(new Product("P012", "Silk Scarf", "Accessories", 34.99, 55, "One Size", "Red", "Style Italia"));
        products.add(new Product("P013", "Designer Handbag", "Accessories", 89.99, 30, "Large", "Beige", "Luxury Bags Ltd"));
        products.add(new Product("P014", "Sunglasses", "Accessories", 59.99, 65, "One Size", "Black", "Vision Plus"));
        products.add(new Product("P015", "Watch", "Accessories", 149.99, 20, "One Size", "Silver", "TimeKeepers Europe"));
    }
    
    private void initializePromotions() {
        promotions.add(new Promotion("PR001", "Summer Sale", "20% off all summer items", 
                                     20.0, LocalDate.now().minusDays(10), LocalDate.now().plusDays(20), "All"));
        promotions.add(new Promotion("PR002", "Footwear Flash Sale", "15% off all footwear", 
                                     15.0, LocalDate.now().minusDays(5), LocalDate.now().plusDays(15), "Footwear"));
        promotions.add(new Promotion("PR003", "Accessories Deal", "10% off accessories", 
                                     10.0, LocalDate.now(), LocalDate.now().plusDays(30), "Accessories"));
    }
    
    // User operations
    public User authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
    public void addUser(User user) {
        users.add(user);
    }
    
    // Product operations
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
    
    public Product getProductById(String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }
    
    public List<Product> searchProducts(String keyword) {
        List<Product> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Product product : products) {
            if (product.getProductName().toLowerCase().contains(lowerKeyword) ||
                product.getCategory().toLowerCase().contains(lowerKeyword)) {
                results.add(product);
            }
        }
        return results;
    }
    
    public List<Product> getProductsByCategory(String category) {
        List<Product> results = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategory().equals(category)) {
                results.add(product);
            }
        }
        return results;
    }
    
    public void updateProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(product.getProductId())) {
                products.set(i, product);
                break;
            }
        }
    }
    
    // Transaction operations
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
    
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    
    public String generateTransactionId() {
        return "TXN" + String.format("%05d", transactionCounter++);
    }
    
    // Promotion operations
    public List<Promotion> getAllPromotions() {
        return new ArrayList<>(promotions);
    }
    
    public List<Promotion> getActivePromotions() {
        List<Promotion> activePromos = new ArrayList<>();
        for (Promotion promo : promotions) {
            if (promo.isCurrentlyValid()) {
                activePromos.add(promo);
            }
        }
        return activePromos;
    }
    
    public void addPromotion(Promotion promotion) {
        promotions.add(promotion);
    }
    
    // Reporting operations
    public double getTotalSalesToday() {
        double total = 0.0;
        for (Transaction transaction : transactions) {
            if (transaction.getTransactionDate().toLocalDate().equals(LocalDate.now()) &&
                transaction.getStatus().equals("Completed")) {
                total += transaction.getTotal();
            }
        }
        return total;
    }
    
    public int getTotalTransactionsToday() {
        int count = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getTransactionDate().toLocalDate().equals(LocalDate.now())) {
                count++;
            }
        }
        return count;
    }
}
