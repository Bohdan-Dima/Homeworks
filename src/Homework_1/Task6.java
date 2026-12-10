package Homework_1;

import java.util.Scanner;

public class Task6 {
	public static void main(String[] args) {
//		Напишите фрагмент класса, в котором переменным а и Ь будут присваиваться
//		числовые значения из диапазона «однозначное положительное число». Затем следует присвоить переменной с значение,
//		составленное следующим образом: значение переменной а является
//		числом десятков, значение переменной Ь является числом единиц.
//		Например, если переменной а присваивается значение 4, а переменной
//		Ь - значение 7, то переменная с получает значение 4 7.

		int a, b, sum;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Введіть а");
		a = scanner.nextInt();
		System.out.println("Введіть b");
		b = scanner.nextInt();
		sum = a * 10 + b;
		System.out.println("Число на виході " + sum);
	}

}
