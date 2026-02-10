/**
 * filter implementation
 */
public class ShortWordFilter implements Filter {
    @Override
    public boolean accept(Object x) {
        if (x == null) return false;
        if (!(x instanceof String)) return false;
        return ((String) x).length() < 5;
    }
}
