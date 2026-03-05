package ss9_bt1.ra.entity;

import java.util.Scanner;

public class Student {
    private String studentID;
    private String studentName;
    private int studentAge;
    private String studentMajor;

    public Student() {
    }

    public Student(String studentID, String studentName, int studentAge, String studentMajor) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentAge = studentAge;
        this.studentMajor = studentMajor;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public String getStudentMajor() {
        return studentMajor;
    }

    public void setStudentMajor(String studentMajor) {
        this.studentMajor = studentMajor;
    }
    public void inputData(Scanner sc) {
        System.out.println("Nhập vào mã sinh viên : ");
        this.studentID = sc.nextLine();
        System.out.println("Nhâp vào tên sinh viên : ");
        this.studentName = sc.nextLine();
        System.out.println("Nhập vào tuổi sinh viên : ");
        this.studentAge = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập vào chuyên ngành sinh viên : ");
        this.studentMajor = sc.nextLine();
    }
    public void displayData() {
        System.out.printf("Mã SV : %s | Tên SV : %-15s | Tuổi SV : %d | Chuyên ngành : %s \n", this.studentID, this.studentName, this.studentAge, this.studentMajor);
    }
}
