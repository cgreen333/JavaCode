
public class Truck extends Vehicle {
double loadCap;
double towCap;
//Ceily Green

//default constructor
public Truck() {
	super();
	this.loadCap = 1.0;
	this.towCap = 1.0;
}


//validity checks for the two instance variables of truck
public boolean validLoadCap(double loadCap) {
	return loadCap > 0;
}

public boolean validTowCap(double towCap) {
	return towCap > 0;
}

//Parameterized constructor with validity checks from vehicle class 
public Truck(String manuName, int cylinders, String ownersName, double loadCap, double towCap) {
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
	if(validLoadCap(loadCap)) {
		this.loadCap = loadCap;
	}else {
		this.loadCap = 1.0;
	}
	if(validTowCap(towCap)) {
		this.towCap = towCap;
	}else {
		this.towCap = 1.0;
	}
}

//getters/accessors
public double getLoadCap() {
	return this.loadCap;
}
public double getTowCap() {
	return this.towCap;
}

//setters/mutators
public void setLoadCap(double loadCap) {
	if(validLoadCap(loadCap)) {
		this.loadCap = loadCap;
	}else {
		this.loadCap = 1.0;
	}
}
public void setTowCap(double towCap) {
	if(validTowCap(towCap)) {
		this.towCap = towCap;
	}else {
		this.towCap = 1.0;
	}
}



//equals method
public boolean equals(Truck t) {
	return t.manuName.equals(this.manuName) && t.cylinders == this.cylinders && t.ownersName.equals(this.ownersName)
			&& Math.abs(t.loadCap-this.loadCap) <.01 && Math.abs(t.towCap-this.towCap) <.01;
}

//toString method
public String toString() {
	return "Manufacturer's Name: " + this.manuName + "\nNumber of Cylinders: " + this.cylinders + "\nOwner's Name: " 
			+ this.ownersName + "\nTowing Capacity: " + this.towCap + "\nLoad Capacity: " +this.loadCap;
}











}
