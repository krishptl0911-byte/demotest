package ecommerce;

import java.util.ArrayList;
import java.util.List;

/**
 * A classic "God Class" that does way too much!
 * It handles orders, calculations, emails, and database saving.
 */
public class OrderManager {
    private List<String> items = new ArrayList<>();
    private Customer currentCustomer;
    private double totalAmount;
    
    // Very Long Method with high cyclomatic complexity
    public void processOrder(Customer customer, List<String> cartItems, boolean isHoliday, boolean hasDiscount, String couponCode) {
        this.currentCustomer = customer;
        this.items = cartItems;
        this.totalAmount = 0.0;
        
        System.out.println("Starting order process...");
        
        // 1. Calculate Total (Complex logic)
        for(String item : items) {
            if(item.equals("Laptop")) {
                totalAmount += 1000.0;
            } else if(item.equals("Mouse")) {
                totalAmount += 25.0;
            } else if(item.equals("Keyboard")) {
                totalAmount += 75.0;
            } else if(item.equals("Monitor")) {
                totalAmount += 300.0;
            } else {
                totalAmount += 10.0; // default
            }
        }
        
        // 2. Apply Discounts
        if (hasDiscount) {
            if (couponCode != null && couponCode.equals("SAVE20")) {
                totalAmount = totalAmount * 0.8;
            } else if (couponCode != null && couponCode.equals("SAVE10")) {
                totalAmount = totalAmount * 0.9;
            } else {
                totalAmount = totalAmount * 0.95;
            }
        }
        
        if (isHoliday) {
            totalAmount = totalAmount - 15.0;
        }
        
        if (customer.isVip()) {
            totalAmount = totalAmount * 0.90;
        }
        
        // 3. Tax calculation (Duplicate Code Warning - duplicated in PaymentProcessor)
        double taxRate = 0.08;
        if (customer.getCountry().equals("UK")) {
            taxRate = 0.20;
        } else if (customer.getCountry().equals("IN")) {
            taxRate = 0.18;
        } else if (customer.getCountry().equals("CA")) {
            taxRate = 0.13;
        }
        double finalAmount = totalAmount + (totalAmount * taxRate);
        
        System.out.println("Final amount to pay: " + finalAmount);
        
        // 4. Send Email (Should be a separate class)
        sendConfirmationEmail(customer, finalAmount);
        
        // 5. Save to DB (Should be a separate class)
        saveOrderToDatabase(customer, finalAmount);
    }
    
    private void sendConfirmationEmail(Customer c, double amount) {
        System.out.println("Sending email to " + c.getEmail() + " for amount " + amount);
        // lots of dummy email logic
    }
    
    private void saveOrderToDatabase(Customer c, double amount) {
        System.out.println("Saving order to DB...");
        // lots of database simulation
    }
}
