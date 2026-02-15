package obj;

import org.springframework.stereotype.Component;

@Component
public class Samsung implements Mobile{
	
	public void call() {
		System.out.println("Samsung mobile getteng call...");
	}
}
