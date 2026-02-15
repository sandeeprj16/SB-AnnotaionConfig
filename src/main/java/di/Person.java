package di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// Variable or Field Injection
@Component
public class Person {
	@Value(value="Vishal")
	String name;
	@Value(value="23")
	int age;
	
	public void detail() {
		System.out.println("Name "+name);
		System.out.println("Age "+age);
	}
}
