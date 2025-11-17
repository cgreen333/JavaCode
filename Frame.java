
public class Frame {
double size;
String type;
//ceily green
//Default constructor
public Frame() {
	this.size = 18.5;
	this.type = "Diamond";
}

//creating validsize values
public boolean validSize(double size) {
	return size >= 18.5 && size <= 60;
}

//creating validtype values
public boolean validType(String type) {
	return type.equals("Diamond") || type.equals("Step-Through") || type.equals("Truss") || type.equals("Penny-Farthing");
}

//parameterized constructor
public Frame(double size, String type) {
	if(validSize(size)) {
		this.size = size;
	}else {
		this.size = 18.5;
	}
	if(validType(type)) {
		this.type = type;
	}
	else {
		this.type = "Diamond";
	}
}

//creating getters/accessors

public double getSize() {
	return this.size;
}

public String getType() {
	return this.type;
}

//creating setters/mutators

public void setSize(double size) {
	if(validSize(size)) {
		this.size = size;
	}
	else {
		this.size = 18.5;
	}
}

public void setType(String type) {
	if(validType(type)) {
		this.type = type;
	}
	else {
		this.type = "Diamond";
	}
}

//equals method to check if equivalent
public boolean equals(Frame f) {
	return this.size == f.size && this.type.equals(f.type);
}

//toString method
public String toString() {
	return "[Frame] Size: " + this.size + " Type: " +this.type;
}












}
