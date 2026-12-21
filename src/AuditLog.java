/**
 * Prints a log message when a vehicle parks or leaves.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class AuditLog implements ParkingLotListener {

    /**
     * Print log when a vehicle parks.
     *
     * @param record parking record
     */
    @Override
    public void onVehicleParked(ParkingRecord record) {
        System.out.println("Vehicle " + record.getVehicle().getLicensePlate()
                + " parked at spot " + record.getSpot().getSpotId());
    }

    /**
     * Print log when a vehicle leaves.
     *
     * @param record parking record
     * @param fee parking fee
     */
    @Override
    public void onVehicleUnparked(ParkingRecord record, int fee) {
        System.out.println("Vehicle " + record.getVehicle().getLicensePlate()
                + " left spot " + record.getSpot().getSpotId() + ", fee: " + fee);
    }

    /**
     * Not used here.
     */
    @Override
    public void onLotFull() {
    }

    /**
     * Not used here.
     */
    @Override
    public void onSpotAvailable() {
    }
}
