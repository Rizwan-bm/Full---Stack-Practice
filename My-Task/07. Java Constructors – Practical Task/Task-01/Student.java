public class Student {
    String studentId;
    String studentName;
    String course;

    // Default constructor: sets placeholder values when no info is given yet
    public Student() {
        this.studentId = "Not assigned";
        this.studentName = "Unknown";
        this.course = "Unenrolled";
    }

    // Parameterized constructor: sets all fields from provided arguments
    public Student(String studentId, String studentName, String course) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
    }

    // Copy constructor: creates a new student using values from an existing Student
    public Student(Student other) {
        this.studentId = other.studentId;
        this.studentName = other.studentName;
        this.course = other.course;
    }

    public void displayDetails() {
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Course       : " + course);
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {
        // 1. Default constructor
        Student defaultStudent = new Student();

        // 2. Parameterized constructor
        Student paramStudent = new Student("STU-101", "Nizam", "Computer Science");

        // 3. Copy constructor (cloning paramStudent)
        Student copiedStudent = new Student(paramStudent);

        System.out.println("=== Student Records ===");
        System.out.println("[Default Student]");
        defaultStudent.displayDetails();

        System.out.println("[Parameterized Student]");
        paramStudent.displayDetails();

        System.out.println("[Copied Student]");
        copiedStudent.displayDetails();
    }
}