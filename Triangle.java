package homework2;

public class Triangle implements Shape {

	double sideA;
	double sideB;
	double sideC;
	String color;
	String borderColor;

	public Triangle(double sideA, double sideB, double sideC, String color, String borderColor) {
		this.sideA = sideA;
		this.sideB = sideB;
		this.sideC = sideC;
		this.color = color;
		this.borderColor = borderColor;
	}

	@Override
	public double getPerimeter() {
		return sideA + sideB + sideC;
	}

	@Override
	public double getArea() {
		double p = getPerimeter() / 2;
		return Math.sqrt(p * (p - sideA) * (p - sideB) * (p - sideC));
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
