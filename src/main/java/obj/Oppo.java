package obj;

import org.springframework.stereotype.Component;

@Component
public class Oppo implements Mobile{
	public void call(){
		System.out.println("Oppo ringging");
	}
}
