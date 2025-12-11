package hardCoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class GettingCurrentDateAndExpectedDate {

	public static void main(String[] args) {
		Date date = new Date();
		System.out.println(date);
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentDate = sim.format(date);
		System.out.println(currentDate);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String expectedDate = sim.format(cal.getTime());		
		System.out.println(expectedDate);
	}

}
