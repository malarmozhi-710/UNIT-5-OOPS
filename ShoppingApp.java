import java.util.Scanner;

// Base Class (Inheritance)
class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Method to be overridden
    public double calculatePrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

// Derived Class 1
class Electronics extends Product {

    public Electronics(String name, double price) {
        super(name, price);
    }

    // Method Overriding
    @Override
    public double calculatePrice() {
        return price + (price * 0.18); // 18% tax
    }
}

// Derived Class 2
class Clothing extends Product {

    public Clothing(String name, double price) {
        super(name, price);
    }

    // Method Overriding
    @Override
    public double calculatePrice() {
        return price - (price * 0.10); // 10% discount
    }
}

// Cart Class (Composition: HAS-A Products)
class Cart {
    private Product[] items;
    private int count;

    public Cart(int size) {
        items = new Product[size];
        count = 0;
    }

    public void addProduct(Product p) {
        if (count < items.length) {
            items[count] = p;
            count++;
            System.out.println(" Product added to cart");
        } else {
            System.out.println(" Cart is full");
        }
    }

    public void showCart() {
        System.out.println("\n Cart Items:");
        if (count == 0) {
            System.out.println("Cart is empty");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getName() + " - ₹" + items[i].calculatePrice());
        }
    }

    // Polymorphism used here
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].calculatePrice(); // runtime polymorphism
        }
        return total;
    }
}

// Main Class
public class ShoppingApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart(10); // max 10 products

        int choice;

        do {
            System.out.println("\n Online Shopping Menu");
            System.out.println("1. Add Electronics");
            System.out.println("2. Add Clothing");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product name: ");
                    String eName = sc.nextLine();
                    System.out.print("Enter price: ");
                    double ePrice = sc.nextDouble();

                    Product e = new Electronics(eName, ePrice);
                    cart.addProduct(e);
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String cName = sc.nextLine();
                    System.out.print("Enter price: ");
                    double cPrice = sc.nextDouble();

                    Product c = new Clothing(cName, cPrice);
                    cart.addProduct(c);
                    break;

                case 3:
                    cart.showCart();
                    break;

                case 4:
                    cart.showCart();
                    System.out.println(" Total Amount: ₹" + cart.calculateTotal());
                    break;

                case 5:
                    System.out.println(" Thank you!");
                    break;

                default:
                    System.out.println(" Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}