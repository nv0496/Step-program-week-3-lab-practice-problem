class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean isAvailable;
    private int totalRentedDays;

    private static int totalVehicles = 0;
    private static double totalRevenue = 0;
    private static String companyName;
    private static int rentalDays = 0;

    public Vehicle(String brand, String model, double rentPerDay) {
        this.vehicleId = generateVehicleId();
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
        this.totalRentedDays = 0;
        totalVehicles++;
    }

    public double rentVehicle(int days) {
        if (!isAvailable) {
            System.out.println(vehicleId + " is not available.");
            return 0;
        }
        double rent = calculateRent(days);
        isAvailable = false;
        totalRentedDays += days;
        rentalDays += days;
        System.out.println(vehicleId + " rented for " + days + " days. Rent: " + rent);
        return rent;
    }

    public void returnVehicle() {
        isAvailable = true;
        System.out.println(vehicleId + " has been returned and is now available.");
    }

    public double calculateRent(int days) {
        double rent = rentPerDay * days;
        totalRevenue += rent;
        return rent;
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Rent per Day: " + rentPerDay);
        System.out.println("Available: " + isAvailable);
        System.out.println("Total Rented Days: " + totalRentedDays);
        System.out.println("------------------------");
    }

    public static void setCompanyName(String name) {
        companyName = name;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static double getAverageRentPerDay() {
        return rentalDays == 0 ? 0 : totalRevenue / rentalDays;
    }

    public static void displayCompanyStats() {
        System.out.println("Company: " + companyName);
        System.out.println("Total Vehicles: " + totalVehicles);
        System.out.println("Total Revenue: " + totalRevenue);
        System.out.println("Total Rental Days: " + rentalDays);
        System.out.println("Average Rent per Day: " + getAverageRentPerDay());
        System.out.println("========================");
    }

    private static String generateVehicleId() {
        return String.format("V%03d", totalVehicles + 1);
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle.setCompanyName("Speedy Rentals");

        Vehicle v1 = new Vehicle("Toyota", "Corolla", 1000);
        Vehicle v2 = new Vehicle("Honda", "Civic", 1200);
        Vehicle v3 = new Vehicle("Ford", "EcoSport", 1500);

        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();

        v1.rentVehicle(3);
        v2.rentVehicle(5);
        v1.returnVehicle();

        v1.rentVehicle(2);
        v3.rentVehicle(4);

        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();

        Vehicle.displayCompanyStats();
    }
}
