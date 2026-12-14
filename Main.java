
import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        try {
            manager.loadFromFile();
        } catch (IOException e) {
            System.out.println("Unable to load data.");
        }

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Assign Grade");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Report");
            System.out.println("5. Save Records");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    manager.enrollStudent(
                        new Student(id, name, course, 0)
                    );
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    manager.assignGrade(id, marks);
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    Student s = manager.searchStudent(id);

                    if (s != null) {
                        System.out.println("Name: " + s.getName());
                        System.out.println("Course: " + s.getCourse());
                        System.out.println("Marks: " + s.getMarks());
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    manager.generateReport();
                    break;

                case 5:
                    try {
                        manager.saveToFile();
                    } catch (IOException e) {
                        System.out.println("Error saving data.");
                    }
                    break;

                case 6:
                    try {
                        manager.saveToFile();
                    } catch (IOException e) {
                        System.out.println("Error saving data.");
                    }
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
