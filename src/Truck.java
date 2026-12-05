/**
 * Truck.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class Truck extends Vehicle {

    //The size of the truck.
    private static final int TRUCK_SIZE = 3;

    /**
     * Construct a Truck with the given license plate.
     *
     * @param licensePlate license plate
     */
    public Truck(String licensePlate) {
        super(TRUCK_SIZE, licensePlate);
    }

}
