/**
 * SmallestFitParkingStrategy.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class SmallestFitParkingStrategy extends AbstractParkingStrategy {

    /**
     * Checks if this spot is better: smaller size, then lower floor, then lower id.
     *
     * @param spot the spot to check.
     * @param floor the floor of the spot.
     * @param best the best spot.
     * @param bestFloor the best floor.
     * @return true if the spot to check is better than the current spot.
     */
    @Override
    protected boolean isBetter(ParkingSpot spot, int floor, ParkingSpot best, int bestFloor) {
        if (spot.getMaxVehicleSize() != best.getMaxVehicleSize()) {
            return spot.getMaxVehicleSize() < best.getMaxVehicleSize();
        }
        if (floor != bestFloor) {
            return floor < bestFloor;
        }
        return spot.getSpotId() < best.getSpotId();
    }
}
