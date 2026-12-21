import java.util.Collection;
import java.util.Map;
import java.util.TreeSet;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;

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
    private List<ParkingLotListener> listeners;
    /**
     * Default constructor. Initializes an empty lot.
     */
    public ParkingLot() {
        this.floors = new TreeSet<>((floor1, floor2)
                -> Integer.compare(floor1.getFloorNumber(), floor2.getFloorNumber()));
        this.activeRecords = new LinkedHashMap<>();
        this.parkingLotStrategy = new SmallestFitParkingStrategy();
        this.listeners = new ArrayList<>();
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
        this.listeners = new ArrayList<>();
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
            notifyVehicleParked(record);
            if (isLotFull()) {
                notifyLotFull();
            }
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
        boolean wasFull = isLotFull();
        this.activeRecords.remove(licensePlate);
        record.getSpot().setOccupied(false);
        int fee = calculateFee(durationInMinutes);
        notifyVehicleUnparked(record, fee);
        if (wasFull) {
            notifySpotAvailable();
        }
        return fee;
    }

    /**
     * Returning the current active parking records.
     * @return currently active parking records.
     */
    public Collection<ParkingRecord> getRecords() {
        return new ArrayList<>(this.activeRecords.values());
    }

    /**
     * Add a listener to the parking lot.
     * @param listener listener to add
     */
    public void addListener(ParkingLotListener listener) {
        if (listener != null) {
            this.listeners.add(listener);
        }
    }

    /**
     * Remove a listener from the parking lot.
     * @param listener listener to remove
     */
    public void removeListener(ParkingLotListener listener) {
        this.listeners.remove(listener);
    }

    /**
     * Check if the lot is completely full.
     * @return true if there is at least one spot and all spots are occupied
     */
    private boolean isLotFull() {
        boolean hasSpots = false;
        for (ParkingFloor floor : this.floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                hasSpots = true;
                if (!spot.isOccupied()) {
                    return false;
                }
            }
        }
        return hasSpots;
    }

    /**
     * Notify all the listeners that a vehicle parked.
     * @param record the new parking record
     */
    private void notifyVehicleParked(ParkingRecord record) {
        for (ParkingLotListener listener : new ArrayList<>(this.listeners)) {
            listener.onVehicleParked(record);
        }
    }

    /**
     * Notify all the listeners that a vehicle unparked.
     * @param record the removed parking record.
     * @param fee the calculated fee.
     */
    private void notifyVehicleUnparked(ParkingRecord record, int fee) {
        for (ParkingLotListener listener : new ArrayList<>(this.listeners)) {
            listener.onVehicleUnparked(record, fee);
        }
    }

    /**
     * Notify all the listeners that the lot became full.
     */
    private void notifyLotFull() {
        for (ParkingLotListener listener : new ArrayList<>(this.listeners)) {
            listener.onLotFull();
        }
    }

    /**
     * Notify all the listeners that a spot became available after the lot was full.
     */
    private void notifySpotAvailable() {
        for (ParkingLotListener listener : new ArrayList<>(this.listeners)) {
            listener.onSpotAvailable();
        }
    }
}
