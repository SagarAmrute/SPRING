package in.myjava.driver;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.myjava.bean.Student;

public class UseStudent {

	public static void main(String[] args) {
		ApplicationContext container  = new ClassPathXmlApplicationContext("in/myjava/conf/beanconf.xml");
		
		Student s = (Student) container.getBean("sdobj1");
		System.out.println(s.getRoll() + " = roll");
	}
}
