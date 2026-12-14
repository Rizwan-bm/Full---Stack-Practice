public class Finalkeyword {

	public static void main(String[] args) {
		int a;
		a = 5;
		System.out.println(a);
		a = 10;
		System.out.println(a);

		Real obj = new Real(30);
		obj.display();
		System.out.println(obj.c);
	}

}

final class Real {
	final int c;

	public Real(int c) {
		this.c = c; // Initialized once in the constructor
	}

	public void display() {
		final int b;
		b = 5; // Assigned once
		System.out.println(b);
	}
}