package homework2;

public class Rectangle implements Shape {

	double width;
	double height;
	String color;
	String borderColor;

	public Rectangle(double width, double height, String color, String borderColor) {
		this.width = width;
		this.height = height;
		this.color = color;
		this.borderColor = borderColor;
	}

	@Override
	public double getPerimeter() {
		return 2 * (width + height);
	}

	@Override
	public double getArea() {
		return width * height;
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
