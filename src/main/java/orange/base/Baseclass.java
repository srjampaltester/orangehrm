package orange.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {


//	protected static Properties pro;
//	protected static WebDriver driver;
//	@BeforeMethod
//	public void setup() throws IOException {
//		pro = new Properties();
//		FileInputStream file = new FileInputStream ("C:\\Users\\apple\\eclipse-workspace\\Orangehrm\\Config\\allpro");
//		pro.load(file);
//
//	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		String browser=	pro.getProperty("browser");
//	
//
//
//		if (browser.equalsIgnoreCase("chrome")) {
//			WebDriverManager.chromedriver().setup();
//			driver = new ChromeDriver();
//		} 
//		
//		driver.get( pro.getProperty("url"));
//	}

	
	//  protected static Properties pro;
	    protected static WebDriver driver;

	    
	    @BeforeMethod
	    public void setup() {

	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    }
	    @AfterMethod
	    public void teardown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	

	
	public WebDriver getDriver () {
		return driver ; 
		}
	public void setDriver (WebDriver driver ) {
		this.driver = driver ;
	}}
//
//
//	@AfterMethod
//	public void teardown () {
//		driver.close();
//	}

