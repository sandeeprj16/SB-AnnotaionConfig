package mom;

import org.springframework.stereotype.Component;

@Component
public class Student {
	public void study(){
		System.out.println("i am studing");
	}
	public void play() {
		System.out.println("Now its playing time");
	}
}
