import java.util.Scanner;

class Student {
    private String usn;
    private String name;

    public void acceptDetails(Scanner scanner) {
        System.out.print("Enter USN: ");
        this.usn = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        this.name = scanner.nextLine().trim();
    }

    public void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many students do you want to enter? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        Student[] students = new Student[count];
        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            students[i] = new Student();
            students[i].acceptDetails(scanner);
        }

        System.out.println("\n=== Student Details ===");
        for (Student s : students) {
            s.displayDetails();
        }

        scanner.close();
    }
}
