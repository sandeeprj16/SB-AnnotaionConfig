package di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// Setter Injection
@Component
public class Employee {
	String name;int salary;

	@Value(value="Anirudh")
	public void setName(String name) {
		this.name = name;
	}

	@Value(value = "18000")
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public void display() {
		System.out.println("Name "+name);
		System.out.println("Salary "+salary);
	}
}
