/**
 * Car.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class Car extends Vehicle {

    //The size of the car.
    private static final int CAR_SIZE = 2;
    /**
     * Construct a Car with the given license plate.
     *
     * @param licensePlate license plate
     */
    public Car(String licensePlate) {
        super(CAR_SIZE, licensePlate);
    }

}
