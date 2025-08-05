package hclTech.com.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parametrized {
	WebDriver driver;

	@BeforeSuite
	public void launchbrowser()
	{
		System.setProperty("webdriver.edge.driver",
				"c");
	    driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	       driver.get("https://www.saucedemo.com/");
	       System.out.println("Opened SauceDemo site.");
	   }
	@Parameters({"username","password"})
	   @Test
	   public void test01_enterUsername(String username,String password) {
	       driver.findElement(By.id("user-name")).sendKeys(username);;
	        driver.findElement(By.id("password")).sendKeys(password);}
	        
	 	   
	 	   
	       
	   }
	  //  @Test(groups= {"smoke"})
	  // public void test02_enterPassword() {
	     //  WebElement password = driver.findElement(By.id("password"));
	     //  password.sendKeys("secret_sauce");
	     //  System.out.println("Entered password.");


