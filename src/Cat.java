
public class Cat extends Animal {

    public Cat(String name, int age, String status) {

        super(name, age, status);
    }

    @Override
    public void displayInfo() {
        System.out.println("Cat: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Status: " + getStatus());
    }
}