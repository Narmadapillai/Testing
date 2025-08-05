package hclTech.com.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TstNGEdge {
	
	
	
		 public WebDriver driver;
	 
	     @BeforeMethod
	     public void setup() {
	         // Set the path to the msedgedriver.exe
	         System.setProperty("webdriver.edge.driver","C:\\Users\\pillainarmada.kannan\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	         driver = new EdgeDriver();
	         driver.manage().window().maximize();
	     }
	 
	     @Test
	     public void testEdgeBrowser() {
	         driver.get("https://www.saucedemo.com/");
	        driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("narmada");
			driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("kannan");
			driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
			Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	     }
	 
	     @AfterMethod
	     public void tearDown() {
	         
	             driver.quit();
	     }
	}
	 
	 


