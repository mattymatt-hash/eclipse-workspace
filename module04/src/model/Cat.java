/**
* Matthew Stevens - Mastevens4@dmacc.edu
* CIS171 <yourCRN>
*6-6-2025
*/
//Cat Class  

//Modifications to be made 
//Organize files into packages 
//Add a boolean attribute of your choosing. You can use isVaccinated
//Update the constructors with new attribute
//Create getters and setters for new attribute 
//Collapse methods for readability if you wish
//create update method
//to do -----------below this line----------
//modify a method to use a random number 
//update printInfo Method 
//format the random number to 2 decimal places in the printInfo method
package model;

import java.text.DecimalFormat;
import java.util.Random;

public class Cat {

	private String name;
	private int age;
	private double weight;
	private boolean isSpayed;
	private Random randGen = new Random();
    private char intelligenceLevelScore;  //A,B,C, with A being the highest
    // I assume char wasnt to popular of a choice and thats why i chose it
	
    
    // Default constructor
	public Cat() {
		this.name = "NO name";
		this.age = 0;
		this.weight = 0.0;
		this.isSpayed = false;
	    this.intelligenceLevelScore = 'B';  //char uses single quotes
	}

	// Non Default constructor
	public Cat(String name, int age, double weight) {
		this.name = name;
		this.age = age;
		this.weight = weight;
		this.isSpayed = false;
		this.intelligenceLevelScore = 'B';
	}

	public char getIntelligenceLevelScore() {
	    return intelligenceLevelScore;
	}
	
	public void setIntelligenceLevelScore(char level) {
	    if (level == 'A' || level == 'B' || level == 'C') {
	        this.intelligenceLevelScore = level;
	    } 
	}
	
	    public void updateIntelligenceLevel(char level) {
	        setIntelligenceLevelScore(level);
	    }
	    
	    public boolean isSpayed() {
		return isSpayed;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getWeight() {
		return weight;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public void eat() {
		double weightGain = 0.2 + randGen.nextDouble() * (1.0 - 0.2);
		weight += weightGain;
		System.out.printf("%s ate and gained %.2f lbs. New weight: %.2f lbs%n", name, weightGain, weight);
	}

	public void eat(double amount) {
		weight += amount;
	}

	public void play() {
		weight -= 0.5;
	}

	public void updateSpay() {
		isSpayed = true;
	}

	public void printInfo() {
		DecimalFormat df = new DecimalFormat("#.##");
		System.out.println("My cat is named: " + name);
		System.out.println("My cats's age is: " + age);
	//	System.out.println("My cats's weight is: " + String.format("%.2f", weight));   HOW I WOULD PROBABLY DO IT
		System.out.println("My cat's weight is: " + df.format(weight));   // HOW SHE DID IT IN THE VIDEO
		System.out.println("Spayed: " + (isSpayed ? "Yes" : "No"));
		System.out.println("Intelligence Level: " + intelligenceLevelScore);
	}
}
