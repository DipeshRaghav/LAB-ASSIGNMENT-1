import java.util.*;
public class Student {
    private int rollNo;
    private String name;
    private String course;
    private double marks;
    private char grade;
    public Student() {}
    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo; this.name = name; this.course = course; this.marks = marks;
        calculateGrade();
    }
    public void inputDetails(Scanner sc) {
        System.out.print("Enter Roll No: "); this.rollNo = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: "); this.name = sc.nextLine();
        System.out.print("Enter Course: "); this.course = sc.nextLine();
        System.out.print("Enter Marks: "); this.marks = sc.nextDouble(); sc.nextLine();
        calculateGrade();
    }
    public void displayDetails() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
    public void calculateGrade() {
        if (marks >= 85) grade = 'A';
        else if (marks >= 70) grade = 'B';
        else if (marks >= 50) grade = 'C';
        else grade = 'D';
    }
    public int getRollNo(){return rollNo;}
    public String getName(){return name;}
}
