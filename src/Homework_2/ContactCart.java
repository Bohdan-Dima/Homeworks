package Homework_2;

public class ContactCart {
	private final String fullName;
	private final String phone;

	public ContactCart(String fullName, String phone) {
		super();
		this.fullName = fullName;
		this.phone = phone;
	}

	public void printFrame() {
		System.out.println(border());
		System.out.println("*" + CenterText(fullName, innerWidth()) + "*");
		System.out.println("*" + CenterText(phone, innerWidth()) + "*");
		System.out.println(border());
	}

	public int MaxLenght() {
		return Math.max(fullName.length(), phone.length());
	}

	public int innerWidth() {
		int padding = 4;
		return MaxLenght() + padding;
	}

	public int borderLenght() {
		return innerWidth() + 2;
	}

	public String border() {
		return "*".repeat(borderLenght());
	}

	public static String CenterText(String text, int width) {
		int totalSpace = width - text.length();
		int leftSpace = totalSpace / 2;
		int rightSpace = totalSpace - leftSpace;
		return " ".repeat(leftSpace) + text + " ".repeat(rightSpace);
	}
}
