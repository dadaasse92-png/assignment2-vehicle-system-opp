public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        setDoors(doors);
        setFuelType(fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = Math.max(1, doors);
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        if (fuelType == null || fuelType.isBlank()) {
            this.fuelType = "Petrol";
        } else {
            this.fuelType = fuelType.trim();
        }
    }

    @Override
    public void startEngine() {
        System.out.println("Car [" + brand + "] engine starts smoothly (" + fuelType + ", " + doors + " doors).");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car [" + brand + "] engine stops.");
    }
}