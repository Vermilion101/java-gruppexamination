public abstract class Animal {
    private String name;
    private int age;
    private String status;

    public Animal(String name, int age, String status) {
        this.name = name;

        if (age >= 0) {
            this.age = age;
        } else {
            this.age = 0;
            System.out.println("Age cannot be negative! Age was set to 0.");
        }

        this.status = status;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative!");
        }
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract void displayInfo();
}