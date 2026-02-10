import java.awt.Rectangle;

/**
 * Accepts only Rectangle objects with perimeter of 10 units.
 */
public class BigRectangleFilter implements Filter {
    @Override
    public boolean accept(Object x) {
        if (!(x instanceof Rectangle)) return false;
        Rectangle r = (Rectangle) x;
        double perimeter = 2 * (r.getWidth() + r.getHeight());
        return perimeter > 10;
    }
}
