// Name: Abofour Ferdinard Kumi | ID: 22483364 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
                new Taxi("GT-5678-23", 10.0, true),
                new IntercityBus("AS-4321-22", 50, 20.0, "STC"),
                new VipBus("GW-8765-24", 40, 20.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
