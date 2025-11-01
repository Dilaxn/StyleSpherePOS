package model;

/**
 * Product entity class representing inventory items
 */
public class Product {
    private String productId;
    private String productName;
    private String category; // Apparel, Footwear, Accessories
    private double price;
    private int stockQuantity;
    private String size;
    private String color;
    private String supplier;
    
    // Constructor
    public Product(String productId, String productName, String category, 
                   double price, int stockQuantity, String size, String color, String supplier) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.size = size;
        this.color = color;
        this.supplier = supplier;
    }
    
    // Getters and Setters
    public String getProductId() {
        return productId;
    }
    
    public void setProductId(String productId) {
        this.productId = productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public int getStockQuantity() {
        return stockQuantity;
    }
    
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    public String getSize() {
        return size;
    }
    
    public void setSize(String size) {
        this.size = size;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public String getSupplier() {
        return supplier;
    }
    
    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }
    
    // Method to check if product is in stock
    public boolean isInStock() {
        return stockQuantity > 0;
    }
    
    // Method to update stock after sale
    public void reduceStock(int quantity) {
        this.stockQuantity -= quantity;
    }
    
    @Override
    public String toString() {
        return productName + " - £" + price + " (" + stockQuantity + " in stock)";
    }
}
