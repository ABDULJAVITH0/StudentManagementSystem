import java.util.ArrayList;
import java.util.Scanner;

// This is where the program starts running.
public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Hardcoded admin credentials - only someone who knows these can use the system.
    static final String ADMIN_USERNAME = "javith";
    static final String ADMIN_PASSWORD = "javith@123";

    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();

        // ---------- LOGIN CHECK ----------
        // The admin must log in correctly before the menu even shows up.
        // We allow 3 attempts; after that the program exits.
        if (!login()) {
            System.out.println("Too many failed attempts. Exiting program.");
            return; // stops main() here, program ends
        }

        boolean running = true;

        System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");

        // This loop keeps showing the menu again and again until the user exits.
        while (running) {

            // try/catch: this now only catches BUSINESS errors (duplicate ID,
            // student not found), not typing mistakes - those are handled by
            // the read methods below, which keep re-asking the SAME question
            // until the answer is valid, instead of jumping back to the menu.
            try {
                System.out.println("\n1. Add Student");
                System.out.println("2. Remove Student");
                System.out.println("3. Search by ID (HashMap)");
                System.out.println("4. Search by ID (Binary Search)");
                System.out.println("5. Display All Students");
                System.out.println("6. Display Sorted by Marks");
                System.out.println("7. Exit");

                int choice = readInt("Enter your choice: ");

                if (choice == 1) {
                    int id = readInt("Enter ID: ");
                    String name = readName("Enter Name: ");
                    String course = readName("Enter Course: ");
                    double marks = readDouble("Enter Marks: ");

                    sms.addStudent(new Student(id, name, course, marks));
                    System.out.println("Student added!");

                } else if (choice == 2) {
                    int id = readInt("Enter ID to remove: ");
                    sms.removeStudent(id);
                    System.out.println("Student removed!");

                } else if (choice == 3) {
                    int id = readInt("Enter ID: ");
                    System.out.println(sms.searchByHashMap(id));

                } else if (choice == 4) {
                    int id = readInt("Enter ID: ");
                    Student s = sms.searchByBinarySearch(id);
                    System.out.println(s == null ? "Not found." : s);

                } else if (choice == 5) {
                    printList(sms.getAllStudents());

                } else if (choice == 6) {
                    printList(sms.getSortedByMarks());

                } else if (choice == 7) {
                    System.out.println("Goodbye!");
                    running = false;

                } else {
                    System.out.println("Invalid choice! Please choose 1-7.");
                }

            } catch (Exception e) {
                // Duplicate ID, student not found, etc. - print and go back to menu.
                System.out.println("Invalid: " + e.getMessage());
            }
        }
    }

    // ---------- Admin login ----------
    private static boolean login() {
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter Admin Username: ");
            String username = scanner.nextLine().trim();

            System.out.print("Enter Admin Password: ");
            String password = scanner.nextLine().trim();

            if (username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
                System.out.println("Login successful!");
                return true;
            }

            attempts++;
            System.out.println("Invalid username or password. Attempts left: " + (3 - attempts));
        }

        return false;
    }

    // ---------- Read a whole number ----------
    // If the text typed isn't a valid number, Integer.parseInt throws
    // NumberFormatException. We catch it right here, print "Invalid input",
    // and ask the SAME question again - it does not go back to the menu.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number. Try again.");
            }
        }
    }

    // ---------- Read a decimal number ----------
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number. Try again.");
            }
        }
    }

    // ---------- Read a name/course ----------
    // If the text is empty, or made up ONLY of digits (like "98"), we print
    // "Invalid name" and ask the SAME question again.
    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();

            if (Validator.isValidName(line)) {
                return line;
            }
            System.out.println("Invalid !This Cannot be empty or just numbers. Try again.");
        }
    }

    private static void printList(ArrayList<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}