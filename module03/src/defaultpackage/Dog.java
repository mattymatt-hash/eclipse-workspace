package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 30, 2025  
*/
public class Dog {

    private String name;
    private int age;
    private double weight;

    // No-arg constructor
    public Dog() {
        this.name = "No name";
        this.age = 0;
        this.weight = 0.0;
    }

    // Full constructor
    public Dog(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Eat method that increases weight
    public void eat(double amount) {
        weight += amount;
    }

    // Play method that decreases weight
    public void play(double amount) {
        weight -= amount;
    }

    // Print method
    public void printInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Weight: " + weight);
    }
}
