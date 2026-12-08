import java.util.Scanner;

enum Result {
    PASS,
    FAIL,
    ABSENT
}

class StudentExam {
    private final String usn;
    private final String name;
    private final Integer marks; // Wrapper object (Autoboxing)
    private Result status;

    public StudentExam(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks; // Autoboxing: int -> Integer
        evaluateResult();
    }

    private void evaluateResult() {
        int m = this.marks; // Unboxing: Integer -> int
        if (m == -1) {
            this.status = Result.ABSENT;
        } else if (m >= 40) {
            this.status = Result.PASS;
        } else {
            this.status = Result.FAIL;
        }
    }

    public void displayResult() {
        int unboxedMarks = marks; // Unboxing
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN     : " + usn);
        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + (unboxedMarks == -1 ? "N/A (-1)" : unboxedMarks));
        System.out.println("Status  : " + status);
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Marks (-1 for Absent, 0-100 otherwise): ");
        int inputMarks = sc.nextInt();

        StudentExam student = new StudentExam(usn, name, inputMarks);
        student.displayResult();

        sc.close();
    }
}
