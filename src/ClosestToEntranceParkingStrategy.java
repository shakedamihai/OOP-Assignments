import java.util.Collection;

/**
 * ClosestToEntranceParkingStrategy.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */

public class ClosestToEntranceParkingStrategy implements ParkingStrategy {
    /**
     *Find the first fitting unoccupied spot.
     * @param vehicle the vehicle that need a parking spot.
     * @param floors the floor collection.
     * @return the first fit parking spot.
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
                    if (optionalSpot == null || floor.getFloorNumber() < bestFloor
                        || (floor.getFloorNumber() == bestFloor && spot.getSpotId() < optionalSpot.getSpotId())) {
                        optionalSpot = spot;
                        bestFloor = floor.getFloorNumber();
                    }

                }
            }
        }
        return optionalSpot;
    }
}
