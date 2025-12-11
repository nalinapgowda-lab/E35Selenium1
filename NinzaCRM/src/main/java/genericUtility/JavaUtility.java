package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int randomNumber()
	{
		Random rand = new Random();
		int number = rand.nextInt(1000);
		return number;
	}
	
	public String currentDate()
	{
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("MM/dd/yyyy");
		String currentDate = sim.format(date);
		return currentDate;
	}
	
	public String expectedDate()
	{
		Date date = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("MM/dd/yyyy");
		String currentDate = sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String expectedDate = sim.format(cal.getTime());
		return expectedDate;
	}
	
	public char randomAlphabets()
	{
		char letter;
		Random rand = new Random();
		if(rand.nextBoolean()) {
			 letter = (char)('a' + rand.nextInt(26));
		}else {
			 letter = (char)('A' + rand.nextInt(26));
		}
		return letter;

	}

}
