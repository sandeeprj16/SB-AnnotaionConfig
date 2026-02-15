package obj;

import org.springframework.stereotype.Component;

@Component
public class Vivo implements Mobile {
	public void call() {
		System.out.println("vivo is calling..");
	}
}
