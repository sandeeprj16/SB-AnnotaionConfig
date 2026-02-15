package mom;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		ConfigurableApplicationContext cac=new AnnotationConfigApplicationContext(AppConfig.class);
		
		Student student = (Student) cac.getBean(Student.class);
		student.study();
		System.out.println("========");
		Student pl=(Student) cac.getBean("student");
		pl.play();
	}
}
