package Com.Demowebshop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddnewAddress_page {
	
	public AddnewAddress_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "Address_FirstName")
	private WebElement firstnameTextField;
	
	@FindBy(id="Address_LastName")
	private WebElement LastnameTextField;
	
	@FindBy(id="Address_Email")
	private WebElement Emailfield;
	
	@FindBy(id="Address_Company")
	private WebElement AddressCompanyField;
	
	@FindBy(id="Address_CountryId")
	private WebElement CountryDropDown;
	
	
}
