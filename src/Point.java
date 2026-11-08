/**
 * Point.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class Point {
    //the x coordinate
    private double x;
    //the y coordinate
    private double y;

    /**
     * Construct a Point with coordinates `(x, y)`.
     *
     * @param x coordinate x
     * @param y coordinate y
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Getter for coordinate x.
     *
     * @return coordinate x
     */
    public double getX() {

        return this.x;
    }

    /**
     * Getter for coordinate y.
     *
     * @return coordinate y
     */
    public double getY() {
        return this.y;
    }

    /**
     * Setter for coordinate x.
     *
     * @param x coordinate x
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Setter for coordinate y.
     *
     * @param y coordinate y
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Euclidean distance from `this` to `other`.
     *
     * @param other point to calculate distance from
     * @return distance
     */
    public double distance(Point other) {

        return Math.sqrt((this.x - other.x) * (this.x - other.x) + (this.y - other.y) * (this.y - other.y));
    }

    /**
     * Determine whether `this` has the same coordinates as `other`.
     *
     * @param other point to compare against
     * @return `true` if points have the same coordinates, `false` otherwise
     */
    public boolean isEqual(Point other) {

        return  (DoubleCheck.isEqualDouble(this.x, other.x) && DoubleCheck.isEqualDouble(this.y, other.y));
    }

    /**
     * Determine whether `this` belongs to line segment `l`.
     *
     * @param l line segment to check
     * @return `true` if `this` belongs to `l`, `false` otherwise
     */
    public boolean belongsTo(LineSegment l) {
        return DoubleCheck.isPointOnSEgment(this, l.getP1(), l.getP2());
    }
}
