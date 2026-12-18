public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        setCapacity(capacity);
        setNumAxles(numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = Math.max(0.0, capacity);
    }

    public int getNumAxles() {
        return numAxles;
    }

    public void setNumAxles(int numAxles) {
        this.numAxles = Math.max(2, numAxles);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck [" + brand + "] heavy diesel engine starts (" + capacity + "t, " + numAxles + " axles).");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck [" + brand + "] engine stops and air brakes engage.");
    }
}