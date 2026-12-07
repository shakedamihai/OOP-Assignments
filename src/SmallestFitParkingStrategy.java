import java.util.Collection;

/**
 * SmallestFitParkingStrategy.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class SmallestFitParkingStrategy implements ParkingStrategy {
    /**
     *Find the smallest fitting unoccupied spot.
     * @param vehicle the vehicle that need a parking spot.
     * @param floors the floor collection.
     * @return the smallest fit parking spot.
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
     * checks if this spot is better according to the terms.
     * @param spot the spot to check.
     * @param floor the floor of the spot.
     * @param best the best spot.
     * @param bestFloor the best floor.
     * @return true if the spot to check is better than the current spot.
     */
    private boolean isBetter(ParkingSpot spot, int floor, ParkingSpot best, int bestFloor) {
        if (spot.getMaxVehicleSize() != best.getMaxVehicleSize()) {
            return spot.getMaxVehicleSize() < best.getMaxVehicleSize();
        }
        if (floor != bestFloor) {
            return  floor < bestFloor;
        }
        return  spot.getSpotId() < best.getSpotId();
    }
}


