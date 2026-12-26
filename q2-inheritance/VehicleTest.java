/*
 * Name: [Ewura Efua Besima Turkson]
 * Student ID: [22457900]
 * Question: Q2 - Inheritance - Testing
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),
                new Taxi("GW-2222-25", 20.00, true),
                new IntercityBus("AS-3333-26", 45, 30.00, "STC"),
                new VipBus("GT-4444-26", 30, 50.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
