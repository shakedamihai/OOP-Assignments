/**
 * Sign that shows how many parking spots are currently free.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class AvailabilitySign implements ParkingLotListener {
    private int freeSpots;

    /**
     * Constructor.
     *
     * @param freeSpots starting number of free spots
     */
    public AvailabilitySign(int freeSpots) {
        this.freeSpots = freeSpots;
    }

    /**
     * Update count when a vehicle parks.
     *
     * @param record parking record
     */
    @Override
    public void onVehicleParked(ParkingRecord record) {
        this.freeSpots--;
        System.out.println("Free spots: " + this.freeSpots);
    }

    /**
     * Update count when a vehicle leaves.
     *
     * @param record parking record
     * @param fee parking fee
     */
    @Override
    public void onVehicleUnparked(ParkingRecord record, int fee) {
        this.freeSpots++;
        System.out.println("Free spots: " + this.freeSpots);
    }

    /**
     * Print message when the lot is full.
     */
    @Override
    public void onLotFull() {
        System.out.println("Lot is full");
    }

    /**
     * Print message when a spot becomes free again.
     */
    @Override
    public void onSpotAvailable() {
        System.out.println("Spots available");
    }
}
