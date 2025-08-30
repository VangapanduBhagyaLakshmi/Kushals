package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Date;

public class JavaUtility {

	//get system date
		public String generateSystemDateddmmYYYY() {
			Date date=new Date();
			SimpleDateFormat simple_date=new SimpleDateFormat("dd-mm,YYYY");
			String currentdate=simple_date.format(date);
			return currentdate;
			
		}
		public String getSystemDateAndTimeForSS() {
			Date d=new Date();
			String systemDate=d.toString().replaceAll(":", "_").replaceAll(" ", "_");
			return systemDate;
		}
}
