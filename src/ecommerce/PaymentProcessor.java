package ecommerce;

/**
 * Payment Processor that depends on OrderManager and duplicates tax logic.
 */
public class PaymentProcessor {
    
    private OrderManager orderManager; // Circular dependency / tight coupling
    
    public PaymentProcessor(OrderManager manager) {
        this.orderManager = manager;
    }
    
    public void processPayment(Customer customer, double baseAmount) {
        // DUPLICATE CODE: This exact block is in OrderManager.java! 
        // DarkMatter should flag this as Duplicate Code.
        double taxRate = 0.08;
        if (customer.getCountry().equals("UK")) {
            taxRate = 0.20;
        } else if (customer.getCountry().equals("IN")) {
            taxRate = 0.18;
        } else if (customer.getCountry().equals("CA")) {
            taxRate = 0.13;
        }
        double finalAmount = baseAmount + (baseAmount * taxRate);
        
        System.out.println("Charging credit card: $" + finalAmount);
    }
    
    public void refundPayment(double amount) {
        System.out.println("Refunding $" + amount);
    }
}
