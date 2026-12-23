import java.util.ArrayList;
import java.util.List;

public class StudentResultGenerator {

    private static class ResultReport {
        private final List<String> entries = new ArrayList<>();

        public synchronized void recordResult(String studentName, int[] marks) {
            int total = 0;
            for (int mark : marks) {
                total += mark;
            }
            double average = (double) total / marks.length;
            String grade = average >= 75 ? "A" : average >= 60 ? "B" : average >= 50 ? "C" : "F";

            String line = String.format(
                "Student: %-10s | Total: %3d | Avg: %5.2f | Grade: %s",
                studentName, total, average, grade
            );
            entries.add(line);
            System.out.println("Recorded -> " + line);
        }

        public synchronized void printReport() {
            System.out.println("\n=== Final Student Result Report ===");
            for (String entry : entries) {
                System.out.println(entry);
            }
        }
    }

    private static class StudentTask implements Runnable {
        private final String studentName;
        private final int[] marks;
        private final ResultReport report;

        StudentTask(String studentName, int[] marks, ResultReport report) {
            this.studentName = studentName;
            this.marks = marks;
            this.report = report;
        }

        @Override
        public void run() {
            // Simulate grading work
            try {
                Thread.sleep(80);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            report.recordResult(studentName, marks);
        }
    }

    public static void main(String[] args) {
        ResultReport report = new ResultReport();

        Thread[] students = {
            new Thread(new StudentTask("Asha", new int[]{82, 78, 90}, report), "Thread-Asha"),
            new Thread(new StudentTask("Nimal", new int[]{65, 70, 62}, report), "Thread-Nimal"),
            new Thread(new StudentTask("Kavindi", new int[]{91, 88, 95}, report), "Thread-Kavindi"),
            new Thread(new StudentTask("Tariq", new int[]{54, 58, 49}, report), "Thread-Tariq")
        };

        for (Thread studentThread : students) {
            studentThread.start();
        }

        // Wait for all student threads to complete
        for (Thread studentThread : students) {
            try {
                studentThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        report.printReport();
    }
}