package in.myjava.beans;

public class Programmer extends Leptop{
	public void writeCode() {
		boolean res = super.start();
		if(res) {
			System.out.println("coding started ....");
		}
		else {
			System.out.println("could not write the code....");
		}
	}
	
}
