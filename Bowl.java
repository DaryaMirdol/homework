package homework;

public class Bowl {
	int foodAmount;

	public Bowl(int foodAmount) {
		this.foodAmount = foodAmount;
	}

	public boolean hasFood() {
		return foodAmount > 0;
	}

	public void takeFood() {
		if (foodAmount > 0) {
			foodAmount--;
		}
	}

	public void addFood(int amount) {
		foodAmount += amount;
		System.out.println("Добавлено " + amount + " еды. Всего: " + foodAmount);
	}

	public int getFoodAmount() {
		return foodAmount;
	}
}
