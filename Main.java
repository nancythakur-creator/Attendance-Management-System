package Attendance;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {

            System.out.println("ATTENDANCE MANAGEMENT SYSTEM");
            System.out.println("Run as Admin or Student:");
            System.out.println("java attendance.Main admin");
            System.out.println("java attendance.Main user");

        } else if (args[0].equalsIgnoreCase("admin")) {

            Admin.main(args);

        } else if (args[0].equalsIgnoreCase("user")) {

            User.main(args);

        } else {

            System.out.println("Invalid role.");
        }
    }
}