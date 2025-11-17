
public class Vehicle {
//Ceily Green
	String manuName;
	int cylinders;
	String ownersName;
	
	
	public Vehicle() {
		this.manuName = "none";
		this.cylinders = 6;
		this.ownersName = "none";
	}
	
	
	//validity checker
	public boolean validManuName(String manuName) {
		return manuName != null;		
	}
	
	
	public boolean validCylinders(int cylinders) {
		
		return cylinders > 0;
	
	}
	public boolean validOwnersName(String ownersName) {
		return ownersName != null;
	}
	
	//Parameterized constructor
	public Vehicle(String manuName, int cylinders, String ownersName) {
		if(validManuName(manuName)) {
			this.manuName = manuName;
		}else {
			this.manuName = "none";
		}
		if(validCylinders(cylinders)) {
			this.cylinders = cylinders;
		}else {
			this.cylinders = 6;
		}
		if(validOwnersName(ownersName)) {
			this.ownersName = ownersName;
		}else {
			this.ownersName = "none";
		}
	
	
	}
	
	//getters/accessors
	
	public String getManuName() {
		return this.manuName;
	}
	public int getCylinders() {
		return this.cylinders;
	}
	public String getOwnersName() {
		return this.ownersName;
	}
	
	//setters/mutators
	
	public void setManuName(String manuName) {
		if(validManuName(manuName)) {
			this.manuName = manuName;
		}else {
			this.manuName = "none";
		}
	}
	public void setCylinders(int cylinders) {
		if(validCylinders(cylinders)) {
			this.cylinders = cylinders;
		}else {
			this.cylinders = 6;
		}
	}
	public void setOwnersName(String ownersName) {
		if(validOwnersName(ownersName)) {
			this.ownersName = ownersName;
		}else {
			this.ownersName = "none";
		}
	}
	//equals method to see if vehicle = vehicle2
	public boolean equals(Vehicle v) {
		return this.manuName.equals(v.manuName) 
				&& this.cylinders == v.cylinders && this.ownersName.equals(v.ownersName);
	}
	
	//toString method to print class
	public String toString() {
		return "Manufacturer's Name: " + this.manuName + "\nNumber of Cylinders: " + this.cylinders +
				"\nOwner's Name: " + this.ownersName; 
	}
}
