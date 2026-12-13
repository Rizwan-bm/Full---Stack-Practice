package Com.java;

public class Start {

	public static void main(String[] args) {
		People ob = new People();
		ob.abc();
	}

}

abstract class Atm {
	abstract void abc();
}

class People extends Atm {
	@Override
	public void abc() {
		System.out.println("hello");
	}
}

class People2 extends Atm {
	@Override
	public void abc() {
		System.out.println("hii");
	}
}