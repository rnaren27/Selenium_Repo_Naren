package Com.Demowebshop_GenericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String readDataFromPropertyFile (String key) throws IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/AddressFile.rtf");
		Properties pro = new Properties();
		pro.load(fis);
		String value = pro.getProperty(key);
		return value;
		
	}
	public String readDataFromExcelFile (String sheetName, int rowNum, int cellNum) throws IOException {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/AddressFile.rtf");
		Workbook wb = WorkbookFactory.create(fis);
		String value = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		return value;
		
		
	}

}
