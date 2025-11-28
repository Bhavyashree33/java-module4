public class codec {
    
}
// Parent class
class Product {
    int productId;

    // Constructor
    Product(int productId) {
        this.productId = productId;
    }

    // Method to show details
    void showDetails() {
        System.out.println("Product ID: " + productId);
    }
}

// Subclass
class Electronics extends Product {
    int warranty; // in years

    // Constructor
    Electronics(int productId, int warranty) {
        super(productId); // Call parent constructor
        this.warranty = warranty;
    }

    // Overridden method
    @Override
    void showDetails() {
        super.showDetails(); // Call parent method
        System.out.println("Warranty: " + warranty + " years");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Electronics e = new Electronics(101, 2);
        e.showDetails();
    }
}