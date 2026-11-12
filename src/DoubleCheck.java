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
    public static  boolean isPointOnSegment(Point point, Point startPoint, Point endPoint) {
       double minX = Math.min(startPoint.getX(), endPoint.getX());
        double maxX = Math.max(startPoint.getX(), endPoint.getX());
        double minY = Math.min(startPoint.getY(), endPoint.getY());
        double maxY = Math.max(startPoint.getY(), endPoint.getY());

        if ((point.getX() < minX - EPSILON || point.getX() > maxX + EPSILON
        || point.getY() < minY - EPSILON || point.getY() > maxY + EPSILON)) {
            return false;
        }

        double deltaX1 = point.getX() - startPoint.getX();
        double deltaY1 = point.getY() - startPoint.getY();
        double deltaX2 = endPoint.getX() - startPoint.getX();
        double deltaY2 = endPoint.getY() - startPoint.getY();

        return isEqualDouble(deltaX1 * deltaY2, deltaY1 * deltaX2);

    }
}
