package homework;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {
    
    private Triangle triangle = new Triangle();

    @Test
    public void testTriangleArea() {
        double area = triangle.getArea(3, 4, 5);
        assertEquals(6.0, area, 0.001);
    }

    @Test
    public void testInvalidSides() {
        assertThrows(IllegalArgumentException.class, () -> {
            triangle.getArea(1, 2, 10);
        });
    }
}