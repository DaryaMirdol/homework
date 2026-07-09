package homework;

public class Main {
	public static void main(String[] args) {
		System.out.println("Животные\n");
		Dog reks = new Dog("Рекс");
		Dog zeus = new Dog("Зевс");
		Cat bucks = new Cat("Бакс");
		Cat fabbi = new Cat("Фабби");

		reks.run(200);
		reks.run(700);
		reks.swim(7);
		reks.swim(20);

		System.out.println();

		bucks.run(100);
		bucks.run(400);
		bucks.swim(15);

		System.out.println("\nСчетчики\n");
		System.out.println("Всего животных: " + Animal.animalCount);
		System.out.println("Всего собак: " + Dog.dogCount);
		System.out.println("Всего котов: " + Cat.catCount);

		System.out.println("\nМиска с едой\n");

		Bowl bowl = new Bowl(10);
		Cat[] cats = { bucks, fabbi };
		System.out.println("Коты пытаются поесть:");
		for (Cat cat : cats) {
			cat.eat(bowl);
		}

		System.out.println("\nИнформация о сытости котов: ");
		for (Cat cat : cats) {
			cat.printinfo();
		}

		System.out.println("\nДобавляем еду в миску:");
		bowl.addFood(5);

		System.out.println("\nКоты снова пытаются поесть:");
		for (Cat cat : cats) {
			cat.eat(bowl);
		}
	}
}