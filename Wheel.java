
public class Wheel {
double diameter;
double width;
//Ceily Green

//Default constructor
public Wheel() {
	this.diameter = 16;
	this.width = 1;
}

//checking for valid values
public boolean validDiameter(double diameter) {
	return diameter >= 16 && diameter <= 55;
}
//Checking for valid values
public boolean validWidth(double width) {
	return width >= 1 && width <= 2.5;
}


//Parameterized constructor
public Wheel(double diameter, double width) {
	if(validDiameter(diameter)) {
		this.diameter = diameter;
	} else {
		this.diameter = 16;
	}
	if(validWidth(width)) {
		this.width = width;
	} else {
		this.width = 1;
	}
}
//Getters/Accessors
public double getDiameter() {
	return this.diameter;
}

public double getWidth() {
	return this.width;
}

//Setters / mutators 

public void setDiameter(double diameter) {
	if(validDiameter(diameter)) {
		this.diameter = diameter;
	}
	else {
		this.diameter = 16;
	}
}
public void setWidth(double width) {
	if(validWidth(width)) {
		this.width = width;
	}
	else {
		this.width = 1;
	}
}
// equals method to compare the values of both wheels
public boolean equals(Wheel w) {
	return this.diameter == w.diameter && this.width == w.width;
}

//toString method to print 
public String toString() {
	return "[Wheel] Diameter " + this.diameter + " Width: " + this.width;
}







}
