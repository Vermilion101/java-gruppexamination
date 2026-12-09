import java.util.ArrayList;
import java.util.List;

public class Register {
    private List<Animal> animalList;
    
    public Register() {
        animalList = new ArrayList<>();

        animalList.add(new Dog("Max", 3, "Available"));
        animalList.add(new Dog("Buddy", 5, "Adopted"));
        animalList.add(new Cat("Luna", 2, "Available"));
        animalList.add(new Cat("Milo", 4, "Available"));
    }
    
    public void showAll() {
        for (Animal a : animalList) {
            a.displayInfo();
        }
    }

    public void addAnimal(String name, int age, String status) {
        if (age >= 0) {
            animalList.add(new Cat(name, age, status));
            System.out.println(name + " added successfully.");
        } else {
            System.out.println("Age cannot be negative!");
        }
        
    }

    public void searchAnimal(String keyword) {
        int amount = 0;
        for (Animal a : animalList) {
            if (a.getName().toLowerCase().contains(keyword.toLowerCase())) {
                a.displayInfo();
                amount ++;
            }
            if (a.getStatus().toLowerCase().contains(keyword.toLowerCase())) {
                a.displayInfo();
                amount ++;
            }
            //Animal type? cat or dog
        }
        if (amount == 0) {
            System.out.println("No results.");
        }
    }
    
    public void updateAnimal(int number, String name, int age, String status) {
        if (number > 0 && number <= animalList.size()) {
            Animal animal = animalList.get(number - 1);
            animal.setName(name);
            animal.setAge(age);
            animal.setStatus(status);
        }
    }

    public void removeAnimal(int number) {
        if (number > 0 && number <= animalList.size()) {
            animalList.remove(number -1);
            System.out.println("Animal deleted successfully.");
        } else {
            System.out.println("Invalid input!");
        }
    }
}
