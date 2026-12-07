
public class Constructor {
    private final String name;
    private final int age;

    // Constructor
    public Constructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        // Create an object of the Constructor class
        Constructor person = new Constructor("mars", 20);
        person.displayInfo();
    }
}