/**
 * LineSegment.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */
public class LineSegment {
    //the first point of the line
    private Point p1;
    //the second point of the line;
    private Point p2;

    /**
     * Construct a LineSegment with ends `p1` and `p2`.
     *
     * @param p1 first point
     * @param p2 second point
     */
    public LineSegment(Point p1, Point p2) {
        this.p1 = new Point(p1.getX(), p1.getY());
        this.p2 = new Point(p2.getX(), p2.getY());
    }

    /**
     * Getter for first point.
     *
     * @return point p1
     */
    public Point getP1() {
        return new Point(this.p1.getX(), this.p1.getY());
    }

    /**
     * Getter for second point.
     *
     * @return point p2
     */
    public Point getP2() {

        return new Point(this.p2.getX(), this.p2.getY());
    }

    /**
     * Setter for point p1.
     *
     * @param p1 first point
     */
    public void setP1(Point p1) {
        this.p1 = new Point(p1.getX(), p1.getY());
    }

    /**
     * Setter for point p2.
     *
     * @param p2 second point
     */
    public void setP2(Point p2) {
        this.p2 = new Point(p2.getX(), p2.getY());
    }

    /**
     * Length of `this` line segment.
     *
     * @return length
     */
    public double length() {

        return this.p1.distance(this.p2);
    }

    /**
     * Middle point of `this` line segment.
     *
     * @return middle
     */
    public Point middle() {
        return new Point(((this.p1.getX() + this.p2.getX()) / 2.0), ((this.p1.getY() + this.p2.getY()) / 2.0));
    }

    /**
     * Determine whether `this` has the same end-points as `other`.
     *
     * @param other line segment to compare against
     * @return `true` if line segments have the same end-points, `false` otherwise
     */
    public boolean isEqual(LineSegment other) {

        if (other == null) {
            return false;
        }
        return ((this.p1.isEqual(other.p1) && this.p2.isEqual(other.p2))
                || (this.p1.isEqual(other.p2) && this.p2.isEqual(other.p1)));

    }

    /**
     * Determine whether point `p` belongs to `this` line segment.
     *
     * @param p point to check
     * @return `true` if `p` belongs to `this`, `false` otherwise.
     */
    public boolean contains(Point p) {

        double distance1 = this.p1.distance(p);
        double distance2 = this.p2.distance(p);
        double total = this.length();
        return DoubleCheck.isEqual(distance1 + distance2, total);
    }
}
