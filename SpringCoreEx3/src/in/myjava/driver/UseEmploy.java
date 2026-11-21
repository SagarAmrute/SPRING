package in.myjava.driver;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.myjava.bean.Employ;

public class UseEmploy {

	public static void main(String[] args) {
		ApplicationContext container  = new ClassPathXmlApplicationContext("in/myjava/conf/beanconf.xml");
		
		Employ e =  container.getBean(Employ.class);//jab ek hi bean ho 
		//Employ e =  container.getBean("emobj1",Employ.class);    ---- jab  multiple vean ho  

		System.out.println("Id = " +e.getId());
		System.out.println("name = " +e.getName());
		System.out.println("salary = " +e.getSal());
	}
}
