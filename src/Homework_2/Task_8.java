package Homework_2;

public class Task_8 {
	public static void main(String[] args) {
//	Напишите класс, который присваивает переменной х значение 6, а затем
//	выводит на экран: в первой строке - это значение, во второй -
//	квадрат этого значения, в третьей - куб этого значения.

		int a = 6;
		double b = Math.pow(a, 2);
		double c = Math.pow(a, 3);

		System.out.println(a + "\n" + b + "\n" + c);
	}
}
