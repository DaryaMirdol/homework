package homework;

public class Dog extends Animal {
	int maxRun = 500;
	int maxSwim = 10;
	static int dogCount = 0;

	public Dog(String name) {
		super(name);
		dogCount++;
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

		if (distance <= maxSwim) {
			System.out.println(name + " проплыл " + distance + " м.");
		} else {
			System.out.println(name + " не может проплыть " + distance + " м." + " (максимум " + maxSwim + " м.)");
		}
	}
}
