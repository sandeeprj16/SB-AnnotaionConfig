package di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// Constructor Injection
@Component
public class Student {
	String name;
	long phone;
	public Student(@Value(value="Sandeep")String name,@Value(value="987654") long phone) {
		super();
		this.name = name;
		this.phone = phone;
	}
	
	public void display() {
		System.out.println("Name "+name);
		System.out.println("Phone "+phone);
	}
}
