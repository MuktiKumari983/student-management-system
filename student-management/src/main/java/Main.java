import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    if (service.addStudent(new Student(id, name, email))) {
                        System.out.println("Student added successfully.");
                    } else {
                        System.out.println("Student with ID " + id + " already exists.");
                    }
                }
                case 2 -> {
                    List<Student> all = service.getAllStudents();
                    if (all.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : all) {
                            System.out.println(s);
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Enter Student ID to search: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Student found = service.getStudentById(id);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Student with ID " + id + " not found.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter Student ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter New Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter New Email: ");
                    String email = scanner.nextLine();

                    if (service.updateStudent(id, name, email)) {
                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student with ID " + id + " not found.");
                    }
                }
                case 5 -> {
                    System.out.print("Enter Student ID to delete: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (service.deleteStudent(id)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student with ID " + id + " not found.");
                    }
                }
                case 6 -> {
                    running = false;
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid option. Try 1 to 6.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }
}