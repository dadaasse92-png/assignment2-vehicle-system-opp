public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        setName(name);
        setLicenseNumber(licenseNumber);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            this.name = "Unknown Driver";
        } else {
            this.name = name.trim();
        }
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.isBlank()) {
            this.licenseNumber = "N/A";
        } else {
            this.licenseNumber = licenseNumber.trim();
        }
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }

    @Override
    public String toString() {
        return "Driver{name='" + name + "', licenseNumber='" + licenseNumber + "'}";
    }
}