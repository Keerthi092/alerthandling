package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest {
	protected WebDriver driver;
	
	@BeforeClass
//	@Parameters("browser")
	public WebDriver setUp() {
//		switch (browser.toLowerCase()) {
//			case "firefox":
//				driver = new FirefoxDriver();
//				break;
//			case "edge":
//				driver = new EdgeDriver();
//				break;
//			case "chrome":
				driver = new ChromeDriver();
//				break;
//			default:
//				throw new IllegalArgumentException("Browser not supported: " + browser);
//		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
        driver.get("http://demo.automationtesting.in/Alerts.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		return driver;
	}
	
	@AfterClass
	public void tearDown() {
		if (driver != null) {
			System.out.println("----- Closing Resources -----");
			driver.quit();
		}
	}
}