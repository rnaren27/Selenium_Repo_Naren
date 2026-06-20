package Com.Demowebshop_GenericUtility;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
pubic WebDriver driver;
	
	static WebDriver sDriver;

    @BeforeSuite
    public void beforesuite() {
        System.out.println("Before Suite ------ Database Connection");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test ------ Report Generation");
    }

    @BeforeClass
    public void beforeclass() {
       // System.out.println("Before class ------ Browser Setup");
    	
    	if (browser.equalsIgnoreCase("chrome"));
    	System.out.println("Chrome Browser");
    	else if (browser.equalsIgnoreCase ("Firefox Browser"));
    	System.out.println("Firefox browser");
    
    	
    	sDriver = driver;
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.get("https://www.google.com");
    }

    @BeforeMethod
    public void beforemethod() {
        System.out.println("Before method ------ Login to application");
    }
//
    @Test
    public void test() {
        System.out.println("Test execution");
}

}
