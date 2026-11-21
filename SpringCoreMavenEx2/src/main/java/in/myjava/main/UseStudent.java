package in.myjava.main;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.myjava.beans.Student;

public class UseStudent {

	public static void main(String[] args) {
		ApplicationContext container  = new ClassPathXmlApplicationContext("in/myjava/resorces/beanconf.xml");
		
	
		//Student s1 = (Student) container.getBean("sdobj1");
		//Student s1 = container.getBean(Student.class);
		Student s1 = container.getBean("s1",Student.class);
		
		
		System.out.println( "roll="+s1.getRoll()  );
		System.out.println("name="+s1.getName());
		System.out.println("percentage="+s1.getPer());
		
		
	} 
}
