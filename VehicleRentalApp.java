import java.util.Scanner;

// Vehicle Class (Encapsulation)
class Vehicle {
    private String name;
    private double baseRate;
    private double factor;

    // Constructor
    public Vehicle(String name, double baseRate, double factor) {
        this.name = name;
        this.baseRate = baseRate;
        this.factor = factor;
    }

    public String getName() {
        return name;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public double getFactor() {
        return factor;
    }
}

// Rental Service Class (Factor Pattern Logic)
class RentalService {

    // Factor Pattern: cost = baseRate × days × factor
    public double calculateRent(double rate, int days, double factor) {
        return rate * days * factor;
    }
}

// Main Class
public class VehicleRentalApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Vehicles with different factors
        Vehicle car = new Vehicle("Car", 1000, 1.2);
        Vehicle bike = new Vehicle("Bike", 500, 1.0);
        Vehicle scooter = new Vehicle("Scooter", 300, 0.8);

        RentalService service = new RentalService();

        System.out.println("🚗 Vehicle Rental System (Factor Based)");
        System.out.println("1. Car (Factor 1.2)");
        System.out.println("2. Bike (Factor 1.0)");
        System.out.println("3. Scooter (Factor 0.8)");

        System.out.print("Choose a vehicle (1-3): ");
        int choice = sc.nextInt();

        Vehicle selected = null;

        switch (choice) {
            case 1:
                selected = car;
                break;
            case 2:
                selected = bike;
                break;
            case 3:
                selected = scooter;
                break;
            default:
                System.out.println("❌ Invalid choice");
                sc.close();
                return;
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        // Factor calculation
        double total = service.calculateRent(
                selected.getBaseRate(),
                days,
                selected.getFactor()
        );

        // Output
        System.out.println("\n🚘 Vehicle: " + selected.getName());
        System.out.println("📅 Days: " + days);
        System.out.println("⚙️ Factor: " + selected.getFactor());
        System.out.println("💰 Total Rent: " + total);

        sc.close();
    }
}