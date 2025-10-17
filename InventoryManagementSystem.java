import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    public String toString(){
        return "Id:" + id + ",Name:"+name+",price:"+price+",Quantity:" + quantity;
    }
    }

   public class InventoryManagementSystem{
    public static void main(String[] args) {
        
    }
    private Set<String>uniqueProductNames;
    private LinkedHashSet<Product>recentlyViewed;
    private TreeSet<Product>lowStockProducts;
    private Scanner scanner;
    public InventoryManagementSystem(){
        
    }



   }