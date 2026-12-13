package Com.java;

public class poly2 {

	public static void main(String[] args) {
		Add ob = new Add();
		System.out.println(ob.abc("vijay", "vijay"));
		Abc ob1 = new Abc();
		ob1.abc();
	}

}

class Add {
	public void abc() {
		System.out.println("hello");
	}

	public int abc(int a, int b, int c) {
		return a + b + c;
	}

	public String abc(String a, String b) {
		return a + "" + b;
	}
}

class Abc extends Add {
    public void abc() {
        System.out.println("hi");
    }
}