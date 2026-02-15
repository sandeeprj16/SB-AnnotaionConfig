package di;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		ConfigurableApplicationContext cac= new AnnotationConfigApplicationContext(AppConfig.class);
		
		ConfigurableApplicationContext Employee = cac;
		Student student=(Student)Employee.getBean(Student.class);
		student.display();
		System.out.println("=====");
		
		Person person=(Person)Employee.getBean("person");
		person.detail();
		System.out.println("=====");
		
		Employee employee=(Employee)cac.getBean("employee");
		employee.display();
		
		System.out.println("=====");
		Car car=(Car) cac.getBean("car");
		car.drive();
		
	}
}
