public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        String mode = hasSidecar ? "with sidecar" : "solo";
        System.out.println("Motorcycle [" + brand + "] engine starts with a roar (" + mode + ").");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle [" + brand + "] engine shuts down.");
    }
}