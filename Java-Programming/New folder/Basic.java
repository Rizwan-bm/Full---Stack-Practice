
package Com.java;

public class Basic {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.brak();
        dog.eat();
    }
}

class Animal {
	public void eat() {
		System.out.println("Eating...");
	}
}

class Dog extends Animal{
	public void brak() {
		System.out.println("barking...");
	}	
}
