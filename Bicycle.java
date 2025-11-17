
public class Bicycle {
String make;
Wheel frontWheel;
Wheel backWheel;
Frame frame;
//Ceily Green
//default constructor
public Bicycle() {
	this.make = "none";
	this.frontWheel = new Wheel();
	this.backWheel = new Wheel();
	this.frame = new Frame();
}

//checking validity
public boolean validMake(String make) {
	return make != null && !make.trim().isEmpty();
	}


public boolean validFrontWheel(Wheel frontWheel) {
	return frontWheel.getDiameter() >= 16 && frontWheel.getDiameter() <= 60
			&& frontWheel.getWidth() >= 1 && frontWheel.getWidth() <= 2.5;

	 }

public boolean validBackWheel(Wheel backWheel) {
	return backWheel.getDiameter() >= 16 && backWheel.getDiameter() <= 60
			&& backWheel.getWidth() >= 1 && backWheel.getWidth() <= 2.5;

	 }
public boolean validFrame(Frame frame) {
	return frame.getSize() >= 18.5 && frame.getSize() <= 60 && 
			frame.getType().equals("Diamond") || frame.getType().equals("Step-Through") 
			|| frame.getType().equals("Truss") ||
			frame.getType().equals("Penny-Farthing");
}

//parameterized constructor
public Bicycle(String make, Wheel frontWheel, Wheel backWheel, Frame frame) {
	if(validMake(make)) {
		this.make = make;
	}else {
		this.make = "none";
	}
	
	if(validFrontWheel(frontWheel)) {
		this.frontWheel = frontWheel;
	} else {
		this.frontWheel = new Wheel();
	}
	if(validBackWheel(backWheel)) {
		this.backWheel = backWheel;
	} else {
		this.backWheel = new Wheel();
	}
	if(validFrame(frame)) {
		this.frame = frame;
	}
	else {
		this.frame = new Frame();
	}
}

// creating getters / accessors

public String getMake() {
	return this.make;
}
public Wheel getFrontWheel() {
	return this.frontWheel;
}
public Wheel getBackWheel() {
	return this.backWheel;
}
public Frame getFrame() {
	return this.frame;
}

//creating setters/mutators

public void setMake(String make) {
	if (validMake(make)) {
		this.make = make;
	}else {
		this.make = "none";
	}
}

public void setFrontWheel(Wheel frontWheel) {
	if(validFrontWheel(frontWheel)) {
		this.frontWheel = frontWheel;
	}else {
		this.frontWheel = new Wheel();
	}
}
public void setBackWheel(Wheel backWheel) {
	if(validBackWheel(backWheel)) {
		this.backWheel = backWheel;
	}else {
		this.backWheel = new Wheel();
	}
}

public void setFrame(Frame frame) {
	if(validFrame(frame)) {
		this.frame = frame;
	}else {
		this.frame = new Frame();
	}
}

//equals method

public boolean equals(Bicycle b) {
	return this.make.equals(b.make) && this.frontWheel == b.frontWheel && this.backWheel == b.backWheel &&
			this.frame.equals(b.frame);
}

//toString method

public String toString() {
	return "[Bicycle] Make: " + this.make + " Front Wheel: " + this.frontWheel + " Back Wheel: " + this.backWheel +
			" Frame: " + this.frame;
}



}
