/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ompac
 */
public class InventoryTracker {
    
    public static void main(String[] args) {
        System.out.println("Inventory Tracker Started");
    }
    
    public static void checkStockLevel(String item, int quantity) {
        System.out.println("Checking stock for: " + item);
        System.out.println("Available quantity: " + quantity);
    }
    
    public static void alertLowStock(String item, int quantity) {
        if (quantity < 5) {
            System.out.println("Low stock alert for: " + item);
        } else {
            System.out.println("Stock level is sufficient for: " + item);
        }
    }
    
    
}
