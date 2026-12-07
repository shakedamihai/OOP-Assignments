import java.util.Collection;

/**
 * Parking Lot Display.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class ParkingLotDisplay {

    /**
     * Print all currently active parking records.
     *
     * @param records the collection of the active parking records to disפךשטץ
     */
    public void displayParkingRecords(Collection<ParkingRecord> records) {
        for (ParkingRecord record : records) {
            System.out.println(record.getSpot().getSpotId() + " : " + record.getVehicle().getLicensePlate());
        }
    }
}
