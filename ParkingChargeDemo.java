interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

abstract class VehicleParking implements ParkingCharge {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking {
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 0) {
            return 0.0;
        }
        if (parkingHours <= 2) {
            return parkingHours * 20.0;
        }
        return (2 * 20.0) + ((parkingHours - 2) * 10.0);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.printf("Total Charge   : Rs. %.2f%n", calculateCharge());
    }
}

class FourWheeler extends VehicleParking {
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four-Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 0) {
            return 0.0;
        }
        if (parkingHours <= 2) {
            return parkingHours * 50.0;
        }
        return (2 * 50.0) + ((parkingHours - 2) * 30.0);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.printf("Total Charge   : Rs. %.2f%n", calculateCharge());
    }
}

public class ParkingChargeDemo {
    public static void main(String[] args) {
        // Runtime polymorphism using ParkingCharge interface reference
        ParkingCharge parking;

        parking = new TwoWheeler("KA-01-AB-1234", 5);
        System.out.println("=== Two-Wheeler Parking ===");
        parking.displayParkingDetails();

        System.out.println();

        parking = new FourWheeler("KA-05-CD-9876", 4);
        System.out.println("=== Four-Wheeler Parking ===");
        parking.displayParkingDetails();
    }
}
