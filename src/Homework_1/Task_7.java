package Homework_1;

import java.util.Scanner;

public class Task_7 {
	public static void main(String[] args) {
//	Напишите фрагмент класса, который присваивает переменной х целочисленное
//	значение, а затем присваивает переменной у треть от значения
//	переменной х.

		int x;
		double y;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Введіть ціле значення");
		x = scanner.nextInt();
		y = x / 3.0;
		System.out.println("Результат " + y);
	}
}
