package in.myjava.main;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.myjava.beans.Leptop;
import in.myjava.beans.Programmer;
import in.myjava.beans.Student;

public class UseBeans {

	public static void main(String[] args) {
		ApplicationContext container  = new ClassPathXmlApplicationContext("in/myjava/resorces/beanconf.xml");
		

		Programmer p = container.getBean(Programmer.class);
		System.out.println("name of programmer:" + p.getName());

		Leptop l = container.getBean(Leptop.class);
		System.out.println("brand of leptop:" + l.getBrand());
		
		
	} 
}
