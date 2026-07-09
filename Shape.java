package homework2;

public interface Shape {

	double getPerimeter();

	double getArea();

	String getColor();

	String getBorderColor();

	default void printinfo() {
		System.out.println("Периметр: " + getPerimeter());
		System.out.println("Площадь: " + getArea());
		System.out.println("Цвет заливки: " + getColor());
		System.out.println("Цвет границы: " + getBorderColor());
		System.out.println();

	}

}
