public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        setBrand(brand);
        setYear(year);
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: Not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            this.brand = "Unknown Brand";
        } else {
            this.brand = brand.trim();
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2030) {
            this.year = 2020;
        } else {
            this.year = year;
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{brand='" + brand + "', year=" + year + "}";
    }
}