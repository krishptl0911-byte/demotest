package ecommerce;

public class Inventory {
    
    public boolean checkStock(String item) {
        System.out.println("Checking database for " + item);
        return true; 
    }
    
    public void deductStock(String item) {
        System.out.println("Removing 1x " + item + " from warehouse.");
    }
}
