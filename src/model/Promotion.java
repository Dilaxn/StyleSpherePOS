package model;

import java.time.LocalDate;

/**
 * Promotion entity class representing discount campaigns
 */
public class Promotion {
    private String promotionId;
    private String promotionName;
    private String description;
    private double discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;
    private String applicableCategory; // All, Apparel, Footwear, Accessories
    private boolean isActive;
    
    // Constructor
    public Promotion(String promotionId, String promotionName, String description,
                     double discountPercentage, LocalDate startDate, LocalDate endDate,
                     String applicableCategory) {
        this.promotionId = promotionId;
        this.promotionName = promotionName;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.startDate = startDate;
        this.endDate = endDate;
        this.applicableCategory = applicableCategory;
        this.isActive = true;
    }
    
    // Check if promotion is currently valid
    public boolean isCurrentlyValid() {
        LocalDate today = LocalDate.now();
        return isActive && !today.isBefore(startDate) && !today.isAfter(endDate);
    }
    
    // Calculate discount amount
    public double calculateDiscount(double amount) {
        if (isCurrentlyValid()) {
            return amount * (discountPercentage / 100);
        }
        return 0.0;
    }
    
    // Getters and Setters
    public String getPromotionId() {
        return promotionId;
    }
    
    public String getPromotionName() {
        return promotionName;
    }
    
    public void setPromotionName(String promotionName) {
        this.promotionName = promotionName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public double getDiscountPercentage() {
        return discountPercentage;
    }
    
    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    public LocalDate getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    
    public String getApplicableCategory() {
        return applicableCategory;
    }
    
    public void setApplicableCategory(String applicableCategory) {
        this.applicableCategory = applicableCategory;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    @Override
    public String toString() {
        return promotionName + " - " + discountPercentage + "% off";
    }
}
