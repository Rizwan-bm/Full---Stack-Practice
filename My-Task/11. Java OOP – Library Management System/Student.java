public class Student extends Person implements Borrowable {
    private final String course;
    private int borrowedCount;

    public Student(int id, String name, String course) {
        super(id, name);
        this.course = course;
        this.borrowedCount = 0;
    }

    public void displayStudentInfo() {
        displayPersonInfo();
        System.out.println("Role   : Student");
        System.out.println("Course : " + course);
        System.out.println("Items Borrowed: " + borrowedCount);
    }

    @Override
    public void borrowItem() {
        borrowedCount++;
        System.out.println("Student " + name + " borrowed a library item (Total: " + borrowedCount + ").");
    }

    @Override
    public void returnItem() {
        if (borrowedCount > 0) {
            borrowedCount--;
            System.out.println("Student " + name + " returned a library item (Remaining: " + borrowedCount + ").");
        } else {
            System.out.println("Student " + name + " has no borrowed items to return.");
        }
    }
}