package Com.java;

public class Example {

	public static void main(String[] args) {
		print ob = new print();
		ob.abc();		

	}

}

interface test {
	default void write () {
		
	}
	void abc ();
}

class print implements test{
	
	@Override
	public void abc () {
		System.out.println("Hii");
	}
}