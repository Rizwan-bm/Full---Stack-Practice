public class rap {

	public static void main(String[] args) {
		Test ob = new Test();
		ob.setValue(1, "apple");
		System.out.println(ob.geta());
		System.out.println(ob.getb());
	}

}

class Test {
	private int a;
	private String b;

	public void setValue(int a, String b) {
		this.a = a;
		this.b = b;
	}

	public int geta() {
		return a;
	}

	public String getb() {
		return b;
	}
}