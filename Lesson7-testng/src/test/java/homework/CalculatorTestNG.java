package homework;

import org.testng.annotations.Test;
import org.testng.Assert;

public class CalculatorTestNG {
    
    private Calculator calculator = new Calculator();

    @Test
    public void testAdd() {
        Assert.assertEquals(calculator.add(2, 3), 5);
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(calculator.subtract(5, 4), 1);
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(calculator.multiply(3, 4), 12);
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(calculator.divide(5, 2), 2.5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        calculator.divide(5, 0);
    }
}