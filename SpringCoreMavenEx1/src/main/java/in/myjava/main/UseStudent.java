package in.myjava.main;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.myjava.beans.Student;

public class UseStudent {

	public static void main(String[] args) {
		ApplicationContext container  = new ClassPathXmlApplicationContext("in/myjava/resorces/beanconf.xml");
		
		Student s = (Student) container.getBean("sdobj1");
		System.out.println(s.getRoll() + " = roll");
	}
}
