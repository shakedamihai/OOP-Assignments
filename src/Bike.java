/**
 * Bike.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class Bike extends Vehicle {

    //The size of the bike.
    private static final int BIKE_SIZE = 1;

    /**
     * Construct a Bike with the given license plate.
     *
     * @param licensePlate license plate
     */
    public Bike(String licensePlate) {
        super(BIKE_SIZE, licensePlate);
    }
}
