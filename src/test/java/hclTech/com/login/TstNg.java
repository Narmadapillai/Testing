package hclTech.com.login;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeSuite;
//import org.testng.asserts.*;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class TstNg {
	WebDriver d;
	@BeforeClass
	
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\pillainarmada.kannan\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.saucedemo.com/");
	}
	@Test
	public void validLoginTest() {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Assert.assertTrue(d.getCurrentUrl().contains("inventory"));
	}
	@Test
	public void invalidTestcase() {
		d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("invalid_user");
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("wrong_password");
		d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		String error = d.findElement(By.cssSelector("h3[data-test='error']")).getText();		
		Assert.assertTrue(error.contains("Username nd password do not match"));
	}
	@AfterClass
	public void driveClosure() {
		
	}
 
}