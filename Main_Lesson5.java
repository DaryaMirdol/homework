package homework;

public class Main_Lesson5 {

	public static int processArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
		if (array == null || array.length != 4) {
			throw new MyArraySizeException("Неверный размер массива. Ожидалось 4х4, получени: "
					+ (array == null ? "null" : array.length + " строк"));
		}
		for (int i = 0; i < array.length; i++) {
			if (array[i] == null || array[i].length != 4) {
				throw new MyArraySizeException("Неверный размер строки" + i + "! Ожидалось 4 элемента, получено: "
						+ (array[i] == null ? "null" : array[i].length));
			}
		}

		int sum = 0;

		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				try {
					int value = Integer.parseInt(array[i][j]);
					sum += value;
				} catch (NumberFormatException e) {
					throw new MyArrayDataException("Неверные данные в ячейке {" + i + "][" + j + "]: \"" + array[i][j]
							+ "\". Ожидалось число");
				}
			}
		}

		return sum;
	}

	public static void main(String[] args) {

		System.out.println("Правильный массив 4х4\n");
		String[][] correctArray = { { "1", "2", "3", "4" }, { "5", "6", "7", "8" }, { "9", "10", "11", "12" },
				{ "13", "14", "15", "16" } };

		try {
			int result = processArray(correctArray);
			System.out.println("Сумма элементов: " + result);
		} catch (MyArraySizeException | MyArrayDataException e) {
			System.out.println("Ошибка: " + e.getMessage());
		}
		System.out.println("\nНеправильный размер массива\n");

		String[][] wrongSizeArray = { { "1", "2", "3" }, { "4", "5", "6" }, { "7", "8", "9" } };

		try {
			int result = processArray(wrongSizeArray);
			System.out.println("Сумма: " + result);
		} catch (MyArraySizeException e) {
			System.out.println("Поймано MyArraySizeException:");
			System.out.println(" " + e.getMessage());
		} catch (MyArrayDataException e) {
			System.out.println("Ошибка: " + e.getMessage());
		}

		System.out.println("\nНеверные данные в массиве\n");

		String[][] wrongDataArray = { { "1", "2", "3", "4" }, { "5", "abc", "7", "8" }, { "9", "10", "11", "12" },
				{ "13", "14", "15", "16" } };

		try {
			int result = processArray(wrongDataArray);
			System.out.println("Сумма: " + result);
		} catch (MyArraySizeException e) {
			System.out.println("Ошибка размера: " + e.getMessage());
		} catch (MyArrayDataException e) {
			System.out.println("Поймано MyArrayDataException:");
			System.out.println(" " + e.getMessage());
		}

		System.out.println("\nДемонстрация ArrayIndexOutOfBoundsException\n");

		String[] testArray = new String[5];

		try {
			System.out.println("Пытаемся получить элемент с индексом 10...");
			String value = testArray[10];
			System.out.println("Значение: " + value);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Поймано исключение:" + e.getClass().getSimpleName());
			System.out.println("Сообщение: " + e.getMessage());
			System.out.println("Программа продолжает работу");
		}
	}
}
