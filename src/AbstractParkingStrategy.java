import java.util.Collection;

/**
 * AbstractParkingStrategy - shared search loop for the parking strategies.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public abstract class AbstractParkingStrategy implements ParkingStrategy {
    /**
     * Find the best fitting unoccupied spot according to isBetter.
     *
     * @param vehicle the vehicle that need a parking spot.
     * @param floors the floor collection.
     * @return the best fit parking spot, or null if none fits.
     */
    @Override
    public ParkingSpot findSpot(Vehicle vehicle, Collection<ParkingFloor> floors) {
        //Vehicle size.
        int vehicleSize = vehicle.getSize();
        //Optional spot to Park.
        ParkingSpot optionalSpot = null;
        //the option for the best floor.
        int bestFloor = 0;

        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (!spot.isOccupied() && spot.getMaxVehicleSize() >= vehicleSize) {
                    if (optionalSpot == null || isBetter(spot, floor.getFloorNumber(), optionalSpot, bestFloor)) {
                        optionalSpot = spot;
                        bestFloor = floor.getFloorNumber();
                    }
                }
            }
        }
        return optionalSpot;
    }

    /**
     * Checks if this spot is better than the current best spot.
     *
     * @param spot the spot to check.
     * @param floor the floor of the spot.
     * @param best the best spot.
     * @param bestFloor the best floor.
     * @return true if the spot to check is better than the current spot.
     */
    protected abstract boolean isBetter(ParkingSpot spot, int floor, ParkingSpot best, int bestFloor);
}
