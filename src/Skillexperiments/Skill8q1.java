package Skillexperiments;
public class Skill8q1 {
	class Vehicle {
	    String name;
	    int speed; 
	    int mileage;

	    Vehicle(String name, int speed, int mileage) {
	        this.name = name;
	        this.speed = speed;
	        this.mileage = mileage;
	    }

	    void display() {
	        System.out.println("Vehicle: " + name);
	        System.out.println("Speed: " + speed + " km/h");
	        System.out.println("Mileage: " + mileage + " km/l");
	    }

	    double estimateCost(double distance, double fuelPrice) {
	        double fuelNeeded = distance / mileage;
	        return fuelNeeded * fuelPrice;
	    }
	}

	
	class Car extends Vehicle {
	    Car(String name, int speed, int mileage) {
	        super(name, speed, mileage);
	    }
	}

	
	}