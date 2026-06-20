package Com.Demowebshop_GenericUtility;

public interface Frameworkconstants {
	
	Javautility jUtil = new Javautility();
	
	String propertyFilepath="./src/test/resources/Commondata.properties";
	
	String excelFilepath= "./src/test/resources/AddressFile.rtf";
	
	String screenshotpath= "./Screenshots" + jUtil.dateAndTime() + ".png";
	
	String reports= "./Reports" + jUtil.dateAndTime() + ".html";
			

}
