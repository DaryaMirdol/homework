package homework;

public class Cat extends Animal {

	int maxRun = 200;
	boolean canSwim = false;
	boolean isFull = false;
	static int catCount = 0;

	public Cat(String name) {
		super(name);
		catCount++;
	}

	@Override
	public void run(int distance) {
		if (distance <= maxRun) {
			System.out.println(name + " пробежал " + distance + " м.");
		} else {
			System.out.println(name + " не может пробежать " + distance + " м. (максимум " + maxRun + " м.)");
		}
	}

	@Override
	public void swim(int distance) {
		if (canSwim) {
			System.out.println(name + " плывет " + distance + " м.");
		} else {
			System.out.println(name + " не умеет плавать");
		}
	}

	public void eat(Bowl bowl) {
		if (!isFull && bowl.hasFood()) {
			bowl.takeFood();
			isFull = true;
			System.out.println(name + " поел и сыт");
		} else if (isFull) {
			System.out.println(name + " уже сыт");
		} else {
			System.out.println(name + " не смог поесть, в миске нет еды");
		}
	}

	public void printinfo() {
		System.out.println(name + ":" + (isFull ? "сыт" : "голоден"));
	}
}
