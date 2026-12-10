public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Encapsulation & Book Setup ===");
        Book book1 = new Book();
        book1.setBookId(101);
        book1.setTitle("Clean Code");
        book1.setAuthor("Robert C. Martin");
        book1.setPrice(4500.0);

        Book book2 = new Book(102, "Effective Java", "Joshua Bloch", 5200.0);
        book2.displayInfo();

        System.out.println("\n=== 2. Abstraction & Runtime Polymorphism ===");
        // Parent reference (LibraryItem) holding a child object (Book)
        LibraryItem item = new Book();
        ((Book) item).setBookId(103);
        ((Book) item).setTitle("Head First Java");
        ((Book) item).setAuthor("Kathy Sierra");
        ((Book) item).setPrice(3800.0);
        item.displayInfo();

        System.out.println("\n=== 3. Inheritance (Person -> Student, Librarian) ===");
        Student student = new Student(201, "Rizwan", "Software Engineering");
        Librarian librarian = new Librarian(301, "Nimal Perera", "Morning Shift");

        student.displayStudentInfo();
        System.out.println("----------------------------------");
        librarian.displayLibrarianInfo();

        System.out.println("\n=== 4. Interface Implementation (Borrowable) ===");
        book1.borrowItem();
        student.borrowItem();
        book1.displayInfo();

        book1.returnItem();
        student.returnItem();
        book1.displayInfo();
    }
}