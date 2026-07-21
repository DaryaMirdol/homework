package homework;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {
    
    private Factorial factorial = new Factorial();

    @Test
    public void testFactorialZero() {
        assertEquals(1, factorial.calculate(0));
    }

    @Test
    public void testFactorialFive() {
        assertEquals(120, factorial.calculate(5));
    }
}