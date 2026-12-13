package Attendance;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class Attendance {

    // Read data from file
    public ArrayList<String> readFile(String file) {

        ArrayList<String> data = new ArrayList<>();

        try (BufferedReader br =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    data.add(line);
                }
            }

        } catch (FileNotFoundException e) {
            // File will be created when data is saved
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        return data;
    }

    // Save data into file
    public boolean saveFile(String file, String data) {

        try (BufferedWriter bw =
                new BufferedWriter(new FileWriter(file, true))) {

            bw.write(data);
            bw.newLine();

            return true;

        } catch (IOException e) {
            System.out.println("Error saving file.");
            return false;
        }
    }

    // Load latest student details
    public ArrayList<Student> getStudents() {

        ArrayList<Student> students = new ArrayList<>();

        for (String line : readFile("students.txt")) {

            String[] data = line.split(",", 2);

            try {
                students.add(new Student(
                    Integer.parseInt(data[0]), data[1]
                ));
            } catch (RuntimeException e) {
                System.out.println("Invalid student record.");
            }
        }

        return students;
    }

    // Find student
    public Student findStudent(int rollNo) {

        for (Student s : getStudents()) {

            if (s.getRollNo() == rollNo) {
                return s;
            }
        }

        return null;
    }

    // Add student
    public void addStudent(int rollNo, String name) {

        if (rollNo <= 0 || name.trim().isEmpty()) {
            System.out.println("Invalid student details.");
            return;
        }

        if (findStudent(rollNo) != null) {
            System.out.println("Roll number already exists.");
            return;
        }

        if (saveFile("students.txt", rollNo + "," + name)) {
            System.out.println("Student added successfully!");
        }
    }

    // View all students
    public void viewStudents() {

        ArrayList<Student> students = getStudents();

        System.out.println("\n===== STUDENT LIST =====");

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }

        System.out.println("Total Students: " + students.size());
    }

    // Method overloading
    public void markAttendance(int rollNo, String status) {

        markAttendance(
            rollNo, status, LocalDate.now().toString()
        );
    }

    // Mark attendance
    public void markAttendance(int rollNo,
                               String status, String date) {

        if (findStudent(rollNo) == null) {
            System.out.println("Student not found.");
            return;
        }

        status = status.trim().toUpperCase();

        if (!status.equals("P") && !status.equals("A")) {
            System.out.println("Enter P or A only.");
            return;
        }

        for (String line : readFile("attendance.txt")) {

            String[] data = line.split(",");

            if (data.length == 3
                    && data[0].equals(String.valueOf(rollNo))
                    && data[1].equals(date)) {

                System.out.println("Attendance already marked.");
                return;
            }
        }

        String record = rollNo + "," + date + "," + status;

        // Multithreading
        Thread t = new Thread(() -> {

            if (saveFile("attendance.txt", record)) {
                System.out.println("Attendance recorded!");
            }
        });

        t.start();

        try {
            t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted.");
        }
    }

    // View everyone's attendance
    public void viewAttendance() {

        viewAttendance(0);
    }

    // View individual student attendance
    public void viewAttendance(int rollNo) {

        boolean found = false;

        System.out.println("\n===== ATTENDANCE RECORDS =====");
        System.out.println("Roll No | Date | Status");

        for (String line : readFile("attendance.txt")) {

            String[] data = line.split(",");

            if (data.length != 3) {
                continue;
            }

            if (rollNo == 0 ||
                    data[0].equals(String.valueOf(rollNo))) {

                String status = data[2].equals("P")
                                ? "Present" : "Absent";

                System.out.println(
                    data[0] + " | " + data[1] + " | " + status
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No attendance records found.");
        }
    }

    // Calculate attendance percentage
    public void percentage(int rollNo) {

        if (findStudent(rollNo) == null) {
            System.out.println("Student not found.");
            return;
        }

        int total = 0;
        int present = 0;

        for (String line : readFile("attendance.txt")) {

            String[] data = line.split(",");

            if (data.length == 3
                    && data[0].equals(String.valueOf(rollNo))) {

                total++;

                if (data[2].equals("P")) {
                    present++;
                }
            }
        }

        if (total == 0) {
            System.out.println("No attendance recorded.");
            return;
        }

        double percent = present * 100.0 / total;

        System.out.println("Total Days: " + total);
        System.out.println("Present Days: " + present);
        System.out.println("Absent Days: " + (total - present));

        System.out.printf("Attendance: %.2f%%\n", percent);
    }
}