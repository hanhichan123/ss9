package ss9_bt2.ra.entity;

public class Dog extends Pet{
    public Dog() {
    }

    public Dog(String petId, String petName, int petAge) {
        super(petId, petName, petAge);
    }

    @Override
    public void speak() {
        super.speak();
        System.out.println("Gâu gâuuu !!!");
    }
}
