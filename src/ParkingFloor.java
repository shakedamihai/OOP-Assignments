import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeSet;

/**
 * ParkingFloor.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class ParkingFloor {

    //Floor number
    private int floorNumber;
    //A Collection of parking spots
    private Collection<ParkingSpot> spots;


    /**
     * Construct a ParkingFloor with the given floor number.
     * A newly created floor has no parking spots.
     *
     * @param floorNumber floor number
     */
    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new TreeSet<>((spots1, spots2) -> Integer.compare(spots1.getSpotId(), spots2.getSpotId()));
    }

    /**
     * Return the floor number.
     *
     * @return floor number
     */
    public int getFloorNumber() {
        return this.floorNumber;
    }

    /**
     * Return the collection of parking spots on this floor.
     *
     * @return collection of parking spots
     */
    public Collection<ParkingSpot> getSpots() {

        return new ArrayList<>(this.spots);
    }

    /**
     * Add a parking spot to this floor.
     *
     * @param spot parking spot to add
     */
    public void addSpot(ParkingSpot spot) {
        this.spots.add(spot);
    }
}
