package hclTech.com.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class With_test_case {
	
	 
	
	 
	
		public WebDriver driver;
		@BeforeSuite
		public void launchIgnoreTest() {
			System.setProperty("webdriver.edge.driver", "C:\\\\Users\\\\pillainarmada.kannan\\\\Downloads\\\\edgedriver_win64\\\\msedgedriver.exe");
	        driver = new EdgeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");
			
		}
		@Test( enabled = false )
		public void testCaseOne() {
			driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("Divya");
		      
		}
		@Ignore
		public void testCaseTwo() {
			
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("qwertyu");
		      
		}
		@Test(enabled = true)
		public void testCaseThree(){
			driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		}
		
		@AfterSuite
		
		public void lauchAfter() {
			
		}
		
		
	 
	}
	 
	 

