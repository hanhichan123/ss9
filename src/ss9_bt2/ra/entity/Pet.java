package ss9_bt2.ra.entity;

import java.util.Scanner;

public class Pet {
    private String petId;
    private String petName;
    private int petAge;

    public Pet() {
    }

    public Pet(String petId, String petName, int petAge) {
        this.petId = petId;
        this.petName = petName;
        this.petAge = petAge;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getPetAge() {
        return petAge;
    }

    public void setPetAge(int petAge) {
        this.petAge = petAge;
    }
    public void inputData(Scanner sc) {
        // Validate mã thú cưng
        while(true) {
            System.out.println("Nhập mã thú cưng (gồm 4 ký tự, ký tự đầu bắt đầu là C hoặc D, 3 ký tự sau là số, không được trùng lặp)");
            String id = sc.nextLine();
            if(id.matches("^[CD]\\d{3}$")){
                this.petId = id;
                break;
            } else {
                System.err.println("Ký tự không hợp lệ !!!");
            }
        }
        // Validate tên thú cưng
        while(true) {
            System.out.println("Nhập tên thú cưng (chuỗi từ 20-50 ký tự)");
            String name = sc.nextLine();
            if (name.length() >= 20 && name.length() <= 50) {
                this.petName = name;
                break;
            } else {
                System.err.println("Tên nhập vào không hơp lệ !!!");
            }
        }
        // Validate tuổi thú cưng
        while(true) {
            System.out.println("Nhập vào tuổi thú cưng (lớn hơn 0)");
            int age = Integer.parseInt(sc.nextLine());
            if(age > 0 ) {
                this.petAge = age;
                break;
            } else {
                System.err.println("Tuổi nhập vào không hợp lệ !!!");
            }
        }
    }
    public void displayData() {
        System.out.printf("Pet ID : %s | Pet Name : %-30s |  Pet Age : %d\n  ", this.petId, this.petName, this.petAge);
    }
    public void speak() {

    }
}
