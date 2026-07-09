package homework2;

public class MainShapes {

	public static void main(String[] args) {

		System.out.println("Геометрические фигуры");

		Circle circle = new Circle(5, "красный", "черный");
		Rectangle rectangle = new Rectangle(4, 6, "синий", "серый");
		Triangle triangle = new Triangle(3, 4, 5, "зеленый", "коричневый");

		System.out.println("Круг");
		circle.printinfo();

		System.out.println("Прямоугольник");
		rectangle.printinfo();

		System.out.println("Треугольник");
		triangle.printinfo();

		System.out.println("Массив фигур\n");
		Shape[] shapes = { circle, rectangle, triangle };

		for (Shape shape : shapes) {
			System.out.println("Периметр: " + shape.getPerimeter());
			System.out.println("Площадь: " + shape.getArea());
			System.out.println();
		}
	}
}
