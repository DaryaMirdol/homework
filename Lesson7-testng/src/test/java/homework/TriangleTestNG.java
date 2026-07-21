package homework;

import org.testng.annotations.Test;
import org.testng.Assert;

public class TriangleTestNG {
    
    private Triangle triangle = new Triangle();

    @Test
    public void testTriangleArea() {
        // Треугольник 3-4-5 (прямоугольный), площадь = 6
        double area = triangle.getArea(3, 4, 5);
        Assert.assertEquals(area, 6.0, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testInvalidSides() {
        triangle.getArea(1, 2, 10);
    }
}