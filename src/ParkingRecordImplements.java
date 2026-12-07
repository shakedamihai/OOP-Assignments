/**
 * ParkingRecordImplements - to save the information of the specific parking together.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */

public class ParkingRecordImplements implements ParkingRecord {
    //The parking spot.
    private ParkingSpot spot;
    //The vehicle.
    private Vehicle vehicle;


    /**
     * Constructor.
     *
     * @param spot the parking spot.
     * @param vehicle the parked vehicle.
     */
    public ParkingRecordImplements(ParkingSpot spot, Vehicle vehicle) {
        this.spot = spot;
        this.vehicle = vehicle;
    }

    /**
     * Get the parking spot.
     *
     * @return the parking spot.
     */
    @Override
    public ParkingSpot getSpot() {
        return spot;
    }

    /**
     * Get the parked vehicle.
     *
     * @return the license plate.
     */
    @Override
    public Vehicle getVehicle() {
        return this.vehicle;
    }
}
