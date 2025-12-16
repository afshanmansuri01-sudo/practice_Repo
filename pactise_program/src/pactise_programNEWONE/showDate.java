package pactise_programNEWONE;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class showDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Date dateobj =new Date();
         SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd")  ;
		 String startdate = sim.format(dateobj);
		 System.out.println(startdate);
		  
		Calendar cal = sim.getCalendar();
		cal.add(Calendar . DAY_OF_MONTH,-30);
		String enddaterequied = sim.format(cal.getTime());
		 System.out.println(enddaterequied);

	}

}
