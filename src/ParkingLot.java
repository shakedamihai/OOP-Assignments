import java.util.Collection;
import java.util.Map;
import java.util.TreeSet;
import java.util.LinkedHashMap;
import java.util.ArrayList;

/**
 * ParkingLot.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class ParkingLot {

    public static final int HOURLY_RATE = 10;
    private Collection<ParkingFloor> floors;
    private Map<String, ParkingRecord> activeRecords;
    private ParkingStrategy parkingLotStrategy;
    private static final int FREE_DURATION_TIME = 15;
    private static final int HOUR = 60;
    /**
     * Default constructor. Initializes an empty lot.
     */
    public ParkingLot() {
        this.floors = new TreeSet<>((floor1, floor2)
                -> Integer.compare(floor1.getFloorNumber(), floor2.getFloorNumber()));
        this.activeRecords = new LinkedHashMap<>();
        this.parkingLotStrategy = new SmallestFitParkingStrategy();
    }
    /**
     *Constructor with parking strategy.
     *  @param parkingStrategy the choose's strategy.
     */
    public ParkingLot(ParkingStrategy parkingStrategy) {
        this.floors = new TreeSet<>((floor1, floor2)
                -> Integer.compare(floor1.getFloorNumber(), floor2.getFloorNumber()));
        this.activeRecords = new LinkedHashMap<>();
        this.parkingLotStrategy = parkingStrategy;
    }

    /**
     * Return the collection of floors in the parking lot.
     * @return collection of floors
     */
    public Collection<ParkingFloor> getFloors() {
        return new ArrayList<>(this.floors);
    }

    /**
     * Add a floor to the parking lot.
     * @param floor floor to add
     */
    public void addFloor(ParkingFloor floor) {
        this.floors.add(floor);
    }

    /**
     * Calculate the parking fee.
     * @param durationInMinutes duration the vehicle was parking
     * @return calculated parking fee
     */
    private int calculateFee(int durationInMinutes) {
        if (durationInMinutes <= FREE_DURATION_TIME) {
            return 0;
        }
        if (durationInMinutes % HOUR > 0) {
            return (((durationInMinutes / HOUR) + 1) * HOURLY_RATE);
        }
        return ((durationInMinutes / HOUR) * HOURLY_RATE);
    }

    /**
     * Attempt to park the provided vehicle in the parking lot.
     *
     * @param v vehicle to park
     * @return `true` if successful, `false` otherwise
     */
    public boolean parkVehicle(Vehicle v) {
        ParkingSpot spot = this.parkingLotStrategy.findSpot(v, this.floors);
        if (spot != null) {
            spot.setOccupied(true);
            ParkingRecord record = new ParkingRecordImplements(spot, v);
            this.activeRecords.put(v.getLicensePlate(), record);
            return true;
        }
        return false;
    }

    /**
     * Unpark the vehicle associated with the given license plate.
     * Return the calculated parking fee, or `-1` if not found.
     *
     * @param licensePlate   license plate of the vehicle to unpark
     * @param durationInMinutes duration the vehicle was parked
     * @return parking fee, or `-1` if not found
     */
    public int unparkVehicle(String licensePlate, int durationInMinutes) {
        //Information of the specific parking.
        ParkingRecord record = this.activeRecords.get(licensePlate);
        if (record == null) {
            return -1;
        }
        this.activeRecords.remove(licensePlate);
        record.getSpot().setOccupied(false);
        return calculateFee(durationInMinutes);
    }

    /**
     * Returning the current active parking records.
     * @return currently active parking records.
     */
    public Collection<ParkingRecord> getRecords() {
        return new ArrayList<>(this.activeRecords.values());
    }
}
