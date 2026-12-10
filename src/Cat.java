
public class Cat extends Animal {
    private String species;

    public Cat(String name, int age, String status) {
        super(name, age, status);
        this.species = "Cat";
    }

    public String getSpecies() {
        return species;
    }

    @Override
    public void displayInfo() {
        System.out.println("Cat: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Status: " + getStatus());
        System.out.println("Species: " + getSpecies());
    }
}
