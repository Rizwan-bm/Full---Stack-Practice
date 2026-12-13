package Com.java;

public class poly {

	public static void main(String[] args) {
		Add ob = new Add();
		System.out.println(ob.abc(5, 5));
	}

}

class Add {
	public int abc(int a, int b) {
		return a + b;
	}

	public int abc(int a, int b, int c) {
		return a + b + c;
	}

	public String abc(String a, String b) {
		return a + "" + b;
	}
}

