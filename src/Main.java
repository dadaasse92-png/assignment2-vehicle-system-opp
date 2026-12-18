public class Main {
    public static void main(String[] args) {
        // Drivers (aggregation: driver1 drives multiple vehicles)
        Driver driver1 = new Driver("Maqsat Narimanov", "KZ-010703");
        Driver driver2 = new Driver("Alikhan Alyiar", "KZ-010708");

        // Subclasses with constructor chaining via super()
        Car car = new Car("Porsche", 2025, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Stella", 2024, false);
        Truck truck = new Truck("Volvo", 2023, 18.5, 3);

        // Assign drivers
        car.assignDriver(driver1);
        motorcycle.assignDriver(driver1);
        truck.assignDriver(driver2);

        // Polymorphic array of Vehicle objects
        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println("----------------------------------------");
        }
    }
}