package Attendance;

import java.util.Scanner;

public class User {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Attendance a = new Attendance();

        System.out.println("===== STUDENT LOGIN =====");

        try {

            System.out.print("Enter roll number: ");
            int rollNo = Integer.parseInt(sc.nextLine());

            Student s = a.findStudent(rollNo);

            if (s == null) {
                System.out.println("Student not registered.");
                return;
            }

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (!password.equals("student" + rollNo)) {
                System.out.println("Incorrect password.");
                return;
            }

            System.out.println("Welcome, " + s.getName() + "!");

            while (true) {

                System.out.println("\n===== STUDENT PANEL =====");
                System.out.println("1. View My Profile");
                System.out.println("2. View My Attendance");
                System.out.println("3. Check My Percentage");
                System.out.println("4. Logout");

                System.out.print("Enter your choice: ");

                try {

                    int choice = Integer.parseInt(
                        sc.nextLine().trim()
                    );

                    switch (choice) {

                        case 1:
                            System.out.println(
                                "Roll Number: " + s.getRollNo()
                            );

                            System.out.println(
                                "Name: " + s.getName()
                            );
                            break;

                        case 2:
                            a.viewAttendance(rollNo);
                            break;

                        case 3:
                            a.percentage(rollNo);
                            break;

                        case 4:
                            System.out.println("Student logged out.");
                            return;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number.");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid roll number.");
        }
    }
}
