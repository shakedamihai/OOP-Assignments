/**
 * DoubleCheck - class for floating-point comparisons.
 *
 * @author Shaked Amihai id 211444161
 * © 2026
 */

public final class DoubleCheck {

    //the number to compare
    public static final double EPSILON = 1e-6;

    /**
     * checks if two doubles are equal according to the EPSILON that defined.
     *
     * @param x the first double value.
     * @param y the second double value.
     * @return true if the difference is smaller than EPSILON, else return false.
     */
    public static boolean isEqualDouble(double x, double y) {

        return Math.abs(x - y) < EPSILON;
    }

    /**
     *determine whether a point lies on a segment.
     * @param point the point to check.
     * @param startPoint teh start.
     * @param endPoint the end.
     * @return true if the point lies on a segment, false otherwise.
     */
    public static  boolean isPointOnSEgment(Point point, Point startPoint, Point endPoint) {
       double distanceStartToPoint = startPoint.distance(point);
       double distanceEndToPoint = endPoint.distance(point);
       double segmentLength = startPoint.distance(endPoint);

       return  isEqualDouble(distanceStartToPoint + distanceEndToPoint, segmentLength);
    }
}
