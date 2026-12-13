package Com.java;
public class StringVsStringBuilderExample {
	
	
    public static void main(String[] args) {
        // --- 1. IMMUTABLE STRING ---
        String str = "Hello";
        
        // This creates a new object in memory, but 'str' reference isn't updated
        str.concat(" World"); 
        System.out.println("String without reassignment: " + str); // Output: Hello
        
        // To keep the change, you must explicitly reassign it
        str = str.concat(" World"); 
        System.out.println("String with reassignment: " + str);    // Output: Hello World

        // --- 2. MUTABLE StringBuilder ---
        StringBuilder sb = new StringBuilder("Hello");
        
        // The append() method modifies the exact same object in place
        sb.append(" World"); 
        System.out.println("StringBuilder after append: " + sb.toString()); // Output: Hello World
    }
}