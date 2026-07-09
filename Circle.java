package homework2;

public class Circle implements Shape {

	double radius;
	String color;
	String borderColor;

	public Circle(double radius, String color, String borderColor) {
		this.radius = radius;
		this.color = color;
		this.borderColor = borderColor;
	}

	@Override
	public double getPerimeter() {
		return 2 * Math.PI * radius;
	}

	@Override
	public double getArea() {
		return Math.PI * radius * radius;
	}

	@Override
	public String getColor() {
		return color;
	}

	@Override
	public String getBorderColor() {
		return borderColor;
	}
}
