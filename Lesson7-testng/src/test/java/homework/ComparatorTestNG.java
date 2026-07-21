package homework;

import org.testng.annotations.Test;
import org.testng.Assert;

public class ComparatorTestNG {
    
    private Comparator comparator = new Comparator();

    @Test
    public void testEqual() {
        Assert.assertTrue(comparator.isEqual(5, 5));
        Assert.assertFalse(comparator.isEqual(5, 3));
    }

    @Test
    public void testGreater() {
        Assert.assertTrue(comparator.isGreater(5, 3));
        Assert.assertFalse(comparator.isGreater(3, 5));
    }

    @Test
    public void testLess() {
        Assert.assertTrue(comparator.isLess(3, 5));
        Assert.assertFalse(comparator.isLess(5, 3));
    }
}