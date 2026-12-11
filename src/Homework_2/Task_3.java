package Homework_2;

public class Task_3 {
	public static void main(String[] args) {
//		Напишите класс, который выводит на экран в первой строке три знака
//		«+»,во второй - четыре знака«!», в третьей - два знака«?».

		char a = '+';
		char b = '!';
		char c = '?';

		String line1 = "+".repeat(3);
		String line2 = "!".repeat(4);
		String line3 = "?".repeat(2);
		System.out.println(line1 + "\n" + line2 + "\n" + line3);

	}
}
