package homework;

import java.lang.reflect.Array;

public class Lesson2 {
	
	public static void main(String[] args) {
		System.out.println("Задание 1:");
		printThreeWords();
		
	    System.out.println("\nЗадание 2:");
	checkSumSign();
	
	    System.out.println("\nЗадание 3: ");
	    printColor();
	    
	System.out.println("\nЗадание 4: ");
	compareNumbers();
	
	System.out.println("\nЗадание 5: ");
	boolean result5 = isSumBetween10And20(5, 7);
	System.out.println("Сумма 5 и 7 в пределах 10-20?" + result5);
	
	System.out.println("\nЗадание 6: ");
	printNumberSign(0);
	printNumberSign(-8);
	printNumberSign(11);
	
	System.out.println("\nЗадание 7: ");
	System.out.println("-8 отрицательное? " + isNegative(-8));
	System.out.println("0 отрицательное? " + isNegative(0));
	System.out.println("20 отрицательное? " + isNegative(20));
	
	System.out.println("\nЗадание 8: ");
	printStringTimes("Darya", 2);
	printStringTimes("Good morning", 5);
	
	System.out.println("\nЗадание 9: ");
	System.out.println("2026 високосный? " + isLeapYear(2026));
	System.out.println("2020 високосный? " + isLeapYear(2020));
	System.out.println("1995 високосный? " + isLeapYear(1995));
	System.out.println("2000 високосный? " + isLeapYear(2000));
	
	System.out.println("\nЗадание 10: ");
	invertArray();
	
	System.out.println("\nЗадание 11: ");
	fillArray1to100();
	
	System.out.println("\nЗадание 12: ");
	multiplyLessThan6();
	
	System.out.println("\nЗадание 13: ");
	fillDiagonal();
	
	System.out.println("\nЗадание 14");
	int[] resultArray = createFilledArray(5, 42);
	System.out.print("Массив из 5 элементов со значением 42: ");
	for (int num : resultArray) {
		System.out.print(num + " ");
	}
	System.out.println();
	
	}


	//Задание 1

	public static void printThreeWords()  {
		System.out.println("Orange");
		System.out.println("Banana");
		System.out.println("Apple");
	}


// Задание 2
public static void checkSumSign() {
	int a = 5;
	int b = -3;
	int sum = a + b;
	if (sum >=0) {
		System.out.println("Сумма положительная");
	} else {
		System.out.println("Сумма отрицательная");
	}		
}
// Задание 3
public static void printColor() {
int value = 50;
if (value <= 0) {
	System.out.println("Красный");
} else if (value <= 100) {
	System.out.println("Желтый");
} else {
	System.out.println("Зеленый");
}
}
// Задание 4
public static void compareNumbers() {
	int a = 15;
	int b = 10;
	if (a >= b) {
		System.out.println("a >= b");
	
	} else {
		System.out.println("a < b");
	}
	}
// Задание 5
public static boolean isSumBetween10And20(int a, int b) {
	int sum = a + b;
	if (sum >= 10 && sum <=20) {
		return true;
	} else {
		return false;
	}
}
// Задание 6
public static void printNumberSign(int number) {
	if (number >= 0) {
		System.out.println("Положительное число");
	} else {
		System.out.println("Отрицательное число");
	}
}
// Задание 7
public static boolean isNegative(int number) {
	return number < 0;
}
// Задание 8
public static void printStringTimes(String text, int times) {
	for (int i = 0; i < times; i++) {
		System.out.println(text);
	}
}
// Задание 9
public static boolean isLeapYear(int year) {
	return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
}
// Задание 10
public static void invertArray() {
    int[] array = {1, 1, 0, 1, 0};
    
    System.out.print("Было: ");
    for (int i = 0; i < array.length; i++) {
        System.out.print(array[i] + " ");
    }
    System.out.println();
    
    for (int i = 0; i < array.length; i++) {
        if (array[i] == 0) {
            array[i] = 1;
        } else {
            array[i] = 0;
        }
    }
    
    System.out.print("Стало: ");
    for (int i = 0; i < array.length; i++) {
        System.out.print(array[i] + " ");
    }
    System.out.println();
}
// Задание 11
    public static void fillArray1to100() {
    	int[] array = new int[100];
    	for (int i = 0; i < array.length; i++) {
    		array[i] = i + 1; 
    	}
    	System.out.print("Массив 1-100: ");
    	for (int i = 0; i <10; i++) {
    		System.out.print(array[i] + " ");
    	}
    	System.out.println("...");
    	}
    // Задание 12
    public static void multiplyLessThan6() {
    	int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 5, 2, 4, 8, 9, 1};
    	for (int i = 0; i < array.length; i++) {
    		if (array[i] < 6) {
    			array[i] *= 2;
    		}
    	}
    	System.out.print("Массив после умножения: ");
    			for (int num: array) {
    				System.out.print(num + " ");
    			}
    			System.out.println();
    				
    		}
    // Задание 13
    public static void fillDiagonal() {
    	int[][] matrix = new int[5][5];
    	for (int i =0; i < 5; i++) {
    		matrix[i][i] = 1;
    	}
    		System.out.println("Матрица с диагональю: ");
    		for (int row = 0; row < 5; row++) {
    			for (int col = 0; col < 5; col++) {
    				System.out.print(matrix[row][col] + " ");
    			}
    			System.out.println();
    			}
    		}
    // Задание 14
    public static int[] createFilledArray(int len, int initialValue) {
    	int[] array = new int[len];
    	for (int i = 0; i < len; i++) {
    		array[i] = initialValue;
    	}
    	return array;
    }
    	}
    
    
    

	



