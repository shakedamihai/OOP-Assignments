/**
 * ParkingRecord - to save the information of the specific parking together.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */

public class ParkingRecord {
    //The parking spot.
    private ParkingSpot spot;
    //License Plate.
    private String licensePlate;


    /**
     * Constructor.
     *
     * @param spot the parking spot.
     * @param licensePlate the license plate of the parked vehicle.
     */
    public ParkingRecord(ParkingSpot spot, String licensePlate) {
        this.spot = spot;
        this.licensePlate = licensePlate;
    }

    /**
     * Get the parking spot.
     *
     * @return the parking spot.
     */
    public ParkingSpot getSpot() {
        return spot;
    }

    /**
     * Get the license plate of the parked vehicle.
     *
     * @return the license plate.
     */
    public String getLicensePlate() {
        return licensePlate;
    }
}
