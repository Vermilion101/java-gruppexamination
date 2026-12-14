public class Dog extends Animal {
    private String species;

    public Dog(String name, int age, String status) {
        super(name, age, status);
        this.species = "Dog";
    }

    public String getSpecies() {
        return species;
    }

    @Override
    public void displayInfo() {
        System.out.println("Dog: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Status: " + getStatus());
        System.out.println("Species: " + getSpecies());
    }
}