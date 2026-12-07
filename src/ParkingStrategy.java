import java.util.Collection;
/**
 * ParkingStrategy.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */

public interface ParkingStrategy {
    /**
     * Finds an appropriate, unoccupied ParkingSpot for the given vehicle.
     * @param vehicle the vehicle
     * @param floors the collection of the floors.
     * @return null if no suitable spot is found.
     */
    ParkingSpot findSpot(Vehicle vehicle, Collection<ParkingFloor> floors);
}

