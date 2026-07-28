import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        login(); // Call login before showing menu

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = getInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> deleteStudent();
                case 4 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Login method with default admin username and password
    static void login() {
        String defaultUser = "durga";
        String defaultPass = "DURGA316";

        System.out.println("=== LOGIN ===");

        while (true) {
            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (username.equals(defaultUser) && password.equals(defaultPass)) {
                System.out.println("Login successful\n");
                break;
            } else {
                System.out.println("Invalid credentials. Please try again.\n");
            }
        }
    }

    static void addStudent() {
        System.out.print("ID: "); int id = getInt();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Age: "); int age = getInt();
        System.out.print("Course: "); String course = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Phone: "); String phone = sc.nextLine();
        System.out.print("Gender: "); String gender = sc.nextLine();
        System.out.print("Department: "); String department = sc.nextLine();
        System.out.print("Enrollment Year: "); int year = getInt();
        System.out.print("GPA: "); double gpa = getDouble();

        students.add(new Student(id, name, age, course, email, phone, gender, department, year, gpa));
        System.out.println("Student added successfully.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(Student::display);
        }
    }

    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = getInt();
        Student found = null;

        for (Student s : students) {
            if (s.getId() == id) {
                found = s;
                break;
            }
        }

        if (found != null) {
            students.remove(found);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    static int getInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    static double getDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid decimal. Try again: ");
            }
        }
    }
}