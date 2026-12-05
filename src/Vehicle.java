/**
 * Vehicle.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public abstract class Vehicle {

    //The size of the vehicle.
    private int size;
    //The license plate.
    private String licensePlate;

    /**
     * Constructor.
     *
     * @param size The size of the vehicle.
     * @param licensePlate The license plate.
     */
    public Vehicle(int size, String licensePlate) {
        this.size = size;
        this.licensePlate = licensePlate;
    }

    /**
     * Return the vehicle size.
     *
     * @return vehicle size
     */
    public int getSize() {
        return this.size;
    }

    /**
     * Return the license plate.
     *
     * @return license plate
     */
    public String getLicensePlate() {
        return this.licensePlate;
    }
}
