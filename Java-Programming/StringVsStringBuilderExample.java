public class StringVsStringBuilderExample {
	
	
    public static void main(String[] args) {
      
        String str = "Hello";
        
       
        String concatenated = str.concat(" World");
        System.out.println("String without reassignment: " + str); // Output: Hello
        System.out.println("Result returned by concat: " + concatenated); // Output: Hello World
        
     
        str = str.concat(" World"); 
        System.out.println("String with reassignment: " + str);    // Output: Hello World

        
        StringBuilder sb = new StringBuilder("Hello");
        
 
        sb.append(" World"); 
        System.out.println("StringBuilder after append: " + sb.toString()); // Output: Hello World
    }
}