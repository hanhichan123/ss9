package ss9_bt1.ra.presentation;

import ss9_bt1.ra.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagement {
    public static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("*********************QUẢN LÝ SINH VIÊN********************");
            System.out.println("1.Hiển thị danh sách sinh viên");
            System.out.println("2.Thêm sinh viên");
            System.out.println("3.Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4.Xóa sinh viên theo mã sinh viên");
            System.out.println("5.Tìm sinh viên theo tên sinh viên");
            System.out.println("6.Thoát");
            System.out.println("Vui lòng chọn từ 1 - 6");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    displayListStudent();
                    break;
                case 2:
                    createrStudent(sc);
                    break;
                case 3:
                    uploadStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    searchStudentByName(sc);
                    break;
                case 6:
                    System.exit(0);
                    break;
            }
        } while (true);
    }

    // case 1 : Hiển thị danh sách sinh viên :
    public static void displayListStudent() {
        System.out.println("Danh sách sinh viên : ");
        for (Student student : students) {
            student.displayData();
        }
    }

    // case2 : Thêm sinh viên
    public static void createrStudent(Scanner sc) {
        Student student = new Student();
        student.inputData(sc);
        students.add(student);
    }
    // Phương thức kiểm tra xem mã sv có tồn tại hay không, nếu không tồn taji trả về null :

    /**
     * check student exits in the list student by their studentCode
     *
     * @param studentId
     * @return the student object if a match return null no student exits with the given studentId
     */

    public static Student findStudentByStudentCode(String studentId) {
        for (Student student : students) {
            if (studentId.equals(student.getStudentID())) {
                return student;
            }
        }
        return null;
    }

    // Upload thông tin sinh  viên :

    public static void uploadStudent(Scanner sc) {
        System.out.println("Nhập vào mã số sinh viên cần sửa : ");
        String studentId = sc.nextLine();
        Student student = findStudentByStudentCode(studentId);
        if (student != null) {
            System.out.println("Nhập vào tên : ");
            student.setStudentName(sc.nextLine());
            System.out.println("Nhập vào tuổi : ");
            student.setStudentAge(Integer.parseInt(sc.nextLine()));
            System.out.println("Nhập vào chuyên ngành : ");
            student.setStudentMajor(sc.nextLine());
        } else {
            System.out.println("Sinh viên không khớp với mã : " + studentId);
        }
    }

    // Xóa sinh viên :

    public static void deleteStudent(Scanner sc) {
        System.out.println("Nhập vào mã sinh viên cần xóa : ");
        String studentId = sc.nextLine();
        Student student = findStudentByStudentCode(studentId);
        if (student != null) {
            students.remove(student);
            System.out.println("Xóa thành công !");

        } else {
            System.out.println("Không tìm thấy mã :  " + studentId);
        }
    }
    // case 5 : Tìm sinh viên theo tên sinh viên :

    public static void searchStudentByName(Scanner sc) {
        System.out.println("Nhập tên sinh viên cần tìm: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Student student : students) {
            if (student.getStudentName().toLowerCase().contains(name.toLowerCase())) {
                student.displayData();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sinh viên tên: " + name);
        }
    }
}
