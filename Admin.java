package Attendance;

import java.util.Scanner;

public class Admin {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Attendance a = new Attendance();

        System.out.println("===== ADMIN LOGIN =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        if (!username.equals("admin") ||
                !password.equals("admin123")) {

            System.out.println("Invalid login details.");
            return;
        }

        System.out.println("Login successful!");

        while (true) {

            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Attendance");
            System.out.println("5. Attendance Percentage");
            System.out.println("6. Logout");

            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(
                    sc.nextLine().trim()
                );

                switch (choice) {

                    case 1:
                        System.out.print("Enter roll number: ");
                        int roll = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();

                        a.addStudent(roll, name);
                        break;

                    case 2:
                        a.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter roll number: ");
                        int r = Integer.parseInt(sc.nextLine());

                        System.out.print("Present(P) or Absent(A): ");
                        String status = sc.nextLine();

                        a.markAttendance(r, status);
                        break;

                    case 4:
                        a.viewAttendance();
                        break;

                    case 5:
                        System.out.print("Enter roll number: ");
                        int id = Integer.parseInt(sc.nextLine());

                        a.percentage(id);
                        break;

                    case 6:
                        System.out.println("Admin logged out.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}