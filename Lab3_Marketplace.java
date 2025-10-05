
interface Sellable {
    void displayItemDetails();
    double getPrice();
}

abstract class Product implements Sellable {
    protected String name;
    protected String category;
    protected double price;

    public Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public abstract double calculateDiscount();

    public double getPrice() {
        return price;
    }

    public void displayItemDetails() {
        System.out.println("Item: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Discounted Price: " + (price - calculateDiscount()));
        System.out.println("---------------------------");
    }
}

class ElectronicItem extends Product {
    public ElectronicItem(String name, double price) {
        super(name, "Electronics", price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.10;
    }
}

class ClothingItem extends Product {
    public ClothingItem(String name, double price) {
        super(name, "Clothing", price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.20;
    }
}

public class Lab3_Marketplace{
    public static void main(String[] args) {
        Sellable laptop = new ElectronicItem("Laptop", 50000);
        Sellable tshirt = new ClothingItem("T-Shirt", 2000);
        laptop.displayItemDetails();
        tshirt.displayItemDetails();
    }
}
