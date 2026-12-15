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
        System.out.println("=== Animals ===");
        int number = 1;

        for (Animal a : animalList) {
            System.out.println(" === " + number + " ===");
            a.displayInfo();
            number ++;
        }
    }

    public void addAnimal(Animal animal) {
        if (animal == null) {
            System.out.println("Animal is invalid!");
        } else {
            animalList.add(animal);
            System.out.println("Animal added successfully.");
        }
        
    }

    public void searchAnimal(String keyword) {
        int amount = 0;
        for (Animal a : animalList) {
            if (a.getName().toLowerCase().contains(keyword.toLowerCase())) {
                a.displayInfo();
                amount ++;
            } else if (a.getStatus().toLowerCase().contains(keyword.toLowerCase())) {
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
        } else {
            System.out.println("Ivalid animal number!");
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
