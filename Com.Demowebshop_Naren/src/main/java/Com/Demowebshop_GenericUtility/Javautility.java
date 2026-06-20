package Com.Demowebshop_GenericUtility;

import java.time.LocalDateTime;

public class Javautility {

	public String dateAndTime() {
		
		
	//Get system current date and time for saving screenshots & reports with the file name
		String date = LocalDateTime.now().toString().replace(":","").replace(".","").replace("-","");
		return date;
		
	}
}
