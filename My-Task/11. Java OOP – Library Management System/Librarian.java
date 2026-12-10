public class Librarian extends Person {
    private final String shift;

    public Librarian(int id, String name, String shift) {
        super(id, name);
        this.shift = shift;
    }

    public void displayLibrarianInfo() {
        displayPersonInfo();
        System.out.println("Role  : Librarian");
        System.out.println("Shift : " + shift);
    }
}