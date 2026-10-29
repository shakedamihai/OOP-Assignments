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

        if (other != null && DoubleCheck.isEqual(this.x, other.x) && DoubleCheck.isEqual(this.y, other.y)) {
            return true;
        }
        return false;
    }

    /**
     * Determine whether `this` belongs to line segment `l`.
     *
     * @param l line segment to check
     * @return `true` if `this` belongs to `l`, `false` otherwise
     */
    public boolean belongsTo(LineSegment l) {
        //the x value of the first point of the line
        double x1 = l.getP1().getX();
        //the x value of the second point of the line
        double x2 = l.getP2().getX();
        //the y value of the first point of the line
        double y1 = l.getP1().getY();
        //the y value of the second point of the line
        double y2 = l.getP2().getY();

        if (this.x < (Math.min(x1, x2) - DoubleCheck.EPSILON) || (this.x > Math.max(x1, x2) + DoubleCheck.EPSILON)
                || this.y < (Math.min(y1, y2) - DoubleCheck.EPSILON)
                || this.y > (Math.max(y1, y2) + DoubleCheck.EPSILON)) {
            return false;
        }
        if (DoubleCheck.isEqual(x1, x2)) {
            return (DoubleCheck.isEqual(this.x, x1));
        }

        //the slope
        double a = (y1 - y2) / (x1 - x2);

        //find the equation of the line
        double b = y1 - a * x1;

        return DoubleCheck.isEqual((a * this.x + b), this.y);
    }
}
