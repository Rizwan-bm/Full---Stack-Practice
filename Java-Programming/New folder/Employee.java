package Com.java;

public class Employee {

	public static void main(String[] args) {
		
		    protected String name;
		    int id;

		    // Constructor to set common employee details
		    public Employee(String name, int id) {
		        this.name = name;
		        this.id = id;
		    }

		    // Displays shared employee info
		    public void displayInfo() {
		        System.out.println("Employee ID  : " + id);
		        System.out.println("Employee Name: " + name);
		    }
		
	}

}
