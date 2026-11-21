package in.myjava.beans;

public class Programmer {
	private Leptop lp;// = new Leptop();  //after making obj of leptop has a  relation stable 
	public Programmer () {
		lp = new Leptop();
	}
	public void writeCode() {
		
		boolean res = lp.start();
		if(res) {
			System.out.println("coding started ....");
		}
		else {
			System.out.println("could not write the code....");
		}
	}
	
}
 