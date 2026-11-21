package in.myjava.beans;

public class Student {
private int roll;
private String name;
private double per;

public Student () {
	System.out.println("student bean created.... ");
}
public int getRoll() {
	return roll;
}
public void setRoll(int roll) {
	System.out.println("roll initialize...");
	this.roll = roll;
}
public String getName() {

	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getPer() {
	return per;
}
public void setPer(double per) {
	this.per = per;
}
 

}
