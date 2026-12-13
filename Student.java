package Attendance;

public class Student extends Person {

    private int rollNo;

    public Student(int rollNo, String name) {
        super(name);
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void display() {
        System.out.println(rollNo + " - " + getName());
    }
}