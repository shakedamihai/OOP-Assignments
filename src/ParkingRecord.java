/**
 * ParkingRecord - links a parked vehicle to its spot.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public interface ParkingRecord {

    /**
     * Return the vehicle associated with this record.
     *
     * @return the parked vehicle
     */
    Vehicle getVehicle();

    /**
     * Return the spot occupied by the vehicle.
     *
     * @return the parking spot
     */
    ParkingSpot getSpot();
}