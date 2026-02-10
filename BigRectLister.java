import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * Creates 10 Rectangles lists those with perimeter > 10 units using "BigRectangleFilter".
 */
public class BigRectLister {
    public static void main(String[] args) {
        List<Rectangle> rects = new ArrayList<>();
        // A mix of rectangles: some small (perimeter <= 10), some big (> 10)
        rects.add(new Rectangle(0, 0, 1, 1));   // perimeter = 4
        rects.add(new Rectangle(0, 0, 2, 2));   // perimeter = 8
        rects.add(new Rectangle(0, 0, 3, 1));   // perimeter = 8
        rects.add(new Rectangle(0, 0, 4, 1));   // perimeter = 10
        rects.add(new Rectangle(0, 0, 5, 1));   // perimeter = 12 -> big
        rects.add(new Rectangle(0, 0, 3, 4));   // perimeter = 14 -> big
        rects.add(new Rectangle(0, 0, 6, 0));   // perimeter = 12 -> big
        rects.add(new Rectangle(0, 0, 10, 1));  // perimeter = 22 -> big
        rects.add(new Rectangle(0, 0, 2, 6));   // perimeter = 16 -> big
        rects.add(new Rectangle(0, 0, 0, 11));  // perimeter = 22 -> big

        BigRectangleFilter filter = new BigRectangleFilter();

        System.out.println("Rectangles with perimeter > 10:");
        int count = 0;
        for (Rectangle r : rects) {
            if (filter.accept(r)) {
                double perimeter = 2.0 * (r.getWidth() + r.getHeight());
                System.out.printf("%d) Rectangle[x=%d,y=%d,w=%d,h=%d] perimeter=%.1f\n",
                        ++count, r.x, r.y, r.width, r.height, perimeter);
            }
        }
        if (count == 0) {
            System.out.println("(none)");
        }
    }
}
