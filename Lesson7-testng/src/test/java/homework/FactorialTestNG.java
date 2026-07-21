package homework;

import org.testng.annotations.Test;
import org.testng.Assert;

public class FactorialTestNG {
    
    private Factorial factorial = new Factorial();

    @Test
    public void testFactorialZero() {
        Assert.assertEquals(factorial.calculate(0), 1);
    }

    @Test
    public void testFactorialOne() {
        Assert.assertEquals(factorial.calculate(1), 1);
    }

    @Test
    public void testFactorialFive() {
        Assert.assertEquals(factorial.calculate(5), 120);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        factorial.calculate(-1);
    }
}