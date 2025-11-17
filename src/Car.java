
public class Car extends Vehicle {
double mileage;
int passengers;
//Ceily Green

//Default constructor
public Car() {
	super();
	this.mileage = 1.0;
	this.passengers = 1;
}

//Validity checking for the two instance variables of car

public boolean validMileage(double mileage) {
	return mileage > 0;
}
public boolean validPassengers(int passengers) {
	return passengers >0;
}


//Parameterized constructor
public Car(String manuName, int cylinders, String ownersName, double mileage, int passengers) {
	if(super.validManuName(manuName)) {
		this.manuName=manuName;
	}else {
		this.manuName = "none";
	}
	if(super.validCylinders(cylinders)) {
		this.cylinders = cylinders;
	}else {
		this.cylinders = 6;
	}
	if(super.validOwnersName(ownersName)) {
		this.ownersName = ownersName;
	}else {
		this.ownersName = "none";
	}
	if(validMileage(mileage)) {
		this.mileage = mileage;
	}else {
		this.mileage = 1.0;
	}
	if(validPassengers(passengers)) {
		this.passengers = passengers;
	}else {
		this.passengers = 1;
	}

}

//getters/accessors

public double getMileage() {
	return this.mileage;
}
public int getPassengers() {
	return this.passengers;
}

//setters/mutators

public void setMileage(double mileage) {
	if(validMileage(mileage)) {
		this.mileage = mileage;
	}else {
		this.mileage = 1.0;
	}
}

public void setPassengers(int passengers) {
	if(validPassengers(passengers)) {
		this.passengers = passengers;
	}else {
		this.passengers= 1;
	}
}

//equals method
public boolean equals(Car c) {
	return c.manuName.equals(this.manuName) && c.cylinders == this.cylinders && c.ownersName.equals(this.ownersName)
			&& Math.abs(c.mileage-this.mileage) <.01 && c.passengers == this.passengers;
}

//toString method
public String toString() {
	return "Manufacturer's Name: " + this.manuName+ "\nNumber of Cylinders: " + this.cylinders +
			"\nOwner's Name: " + this.ownersName + "\nGas Mileage: " + this.mileage +
			"\nNumber of Passengers: " + this.passengers;
}






}
