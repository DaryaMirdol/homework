package homework;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComparatorTest {
    
    private Comparator comparator = new Comparator();

    @Test
    public void testEqual() {
        assertTrue(comparator.isEqual(5, 5));
        assertFalse(comparator.isEqual(5, 3));
    }

    @Test
    public void testGreater() {
        assertTrue(comparator.isGreater(5, 3));
        assertFalse(comparator.isGreater(3, 5));
    }

    @Test
    public void testLess() {
        assertTrue(comparator.isLess(3, 5));
        assertFalse(comparator.isLess(5, 3));
    }
}