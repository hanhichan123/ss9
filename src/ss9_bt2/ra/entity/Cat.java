package ss9_bt2.ra.entity;

public class Cat extends Pet{
    public Cat() {
    }

    public Cat(String petId, String petName, int petAge) {
        super(petId, petName, petAge);
    }

    @Override
    public void speak() {
        super.speak();
        System.out.println("Meo meooo !!!");
    }
}
