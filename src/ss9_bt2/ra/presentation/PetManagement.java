package ss9_bt2.ra.presentation;

import ss9_bt2.ra.entity.Pet;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PetManagement {
    public static List<Pet> pets = new ArrayList<Pet>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ THÚ CƯNG********************");
            System.out.println("1. Hiển thị danh sách thú cưng ");
            System.out.println("2. Thêm thú cưng ");
            System.out.println("3. Gọi tiếng kêu ");
            System.out.println("4. Xóa thú cưng ");
            System.out.println("5. Tìm thú cưng theo tên ");
            System.out.println("6. Thoát ");
            System.out.println("Vui lòng chọn từ 1 - 6 ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    displayPets();
                    break;
                case 2:
                    createPet(sc);
                    break;
                case 3:
                    speakPet(sc);
                    break;
                case 4:
                    deletePet(sc);
                    break;
                case 5:
                    searchPetByNamme(sc);
                    break;
                case 6:
                    System.exit(0);
            }
        } while (true);
    }
    // Case1 : Hiển thị danh sách thú cưng :
    public static void displayPets() {
        System.out.println("Danh sách thú cưng : ");
        for (Pet pet : pets) {
            pet.displayData();
        }
    }
    // Case2 : Thêm thú cưng
    public static void createPet(Scanner sc) {
        Pet  pet = new Pet();
        pet.inputData(sc);
        pets.add(pet);
    }
    // Kiểm tra mã pet có tồn tại không, nếu không trả về giá trị null
    public static Pet checkPet(String petId) {
        for (Pet pet : pets) {
            if (pet.getPetId().equals(petId)) {
                return pet;
            }
        }
        return null;
    }
    // Case 3 : gọi tiếng kêu (Không hiểu đề muốn gọi tiếng kêu ntn ?)
    public static void speakPet(Scanner sc) {
        System.out.println("Nhập vào mã pet : ");
        String petId = sc .nextLine();
        Pet pet = checkPet(petId);
        if (pet != null) {
            pet.displayData();
            pet.speak();
        }else {
            System.err.println("Không tìm thấy mã pet : " + petId);
        }

    }
    // Case 4 : Xóa thú cưng
    public static void deletePet(Scanner sc) {
        System.out.println("Nhập vào mã pet muốn xóa : ");
        String petId = sc.nextLine();
        Pet pet = checkPet(petId);
        if (pet != null) {
            pets.remove(pet);
            System.out.println("Xóa pet thành công !");
        } else {
            System.err.println("Không tìm thấy mã pet : " + petId);
        }
    }
    // Case 5 : Tìm pet theo tên
    public static void searchPetByNamme(Scanner sc) {
        System.out.println("Nhập vào tên Pet cần tìm : ");
        String petName = sc.nextLine();
        boolean found =  false;
        for (Pet pet : pets) {
            if (pet.getPetName().toLowerCase().contains(petName.toLowerCase())) {
                pet.displayData();
                found =  true;
            }
        }
        if (!found) {
            System.err.println("Không tìm thấy Pet tên : " + petName);
        }
    }
}
