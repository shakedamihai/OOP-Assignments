/**
 * Main class to test the parking lot and listeners.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class Main {
    private static final int SPOT_SIZE = 3;
    private static final int TOTAL_SPOTS = 4;
    private static final int DURATION = 90;

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();

        ParkingFloor floor0 = new ParkingFloor(0);
        floor0.addSpot(new ParkingSpot(SPOT_SIZE, 1));
        floor0.addSpot(new ParkingSpot(SPOT_SIZE, 2));

        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot(SPOT_SIZE, 1));
        floor1.addSpot(new ParkingSpot(SPOT_SIZE, 2));

        lot.addFloor(floor0);
        lot.addFloor(floor1);

        lot.addListener(new AvailabilitySign(TOTAL_SPOTS));
        lot.addListener(new AuditLog());

        lot.parkVehicle(new Car("11-111-11"));
        lot.parkVehicle(new Bike("22-222-22"));
        lot.parkVehicle(new Truck("33-333-33"));
        lot.parkVehicle(new Car("44-444-44"));

        lot.unparkVehicle("22-222-22", DURATION);
    }
}
