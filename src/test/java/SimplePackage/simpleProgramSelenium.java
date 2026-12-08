package SimplePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class simpleProgramSelenium {
	
	
	WebDriver driver;
	
	@BeforeClass
	void befclass() {
		System.out.println("This is before class");
	}
	
	@AfterClass
	void Aftclass() {
		System.out.println("This is After class");
	}
	
	@BeforeMethod
	void bmethod() {
		System.out.println("This is Before Method");
	}
	
	@BeforeTest
    public void driverSetup() {
        driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
    } // This closes driverSetup

    @Test(priority=1)
    public void TestOne() {
        System.out.println("Test started successfully!");
        // Your test code here (e.g., driver.findElement...)
    } // This closes TestOne
    
    @Test(priority=2)
    public void TestTwo() {
    	String tit1=driver.getTitle();
        System.out.println("The Title of Page is "+tit1);
        
        // Your test code here (e.g., driver.findElement...)
    } // This closes TestOne
    
    @AfterTest
    public void teardown() {
    	driver.quit();
    	System.out.println("Driver session is closed");
    }
    
    @AfterMethod
	void amethod() {
		System.out.println("This is After Method");
	}


}
