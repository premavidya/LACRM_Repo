package genericUtility;

import java.time.LocalDateTime;
import java.util.Random;


public class JavaUtility {

	public String systemDateTime()
	{
		return LocalDateTime.now().toString().replace(":", "-");
	
	}
	
	public int random()
	{
		Random random = new Random();
		return random.nextInt(1000);
	}
}
