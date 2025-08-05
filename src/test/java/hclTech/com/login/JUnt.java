package hclTech.com.login;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JUnt {
	
		WebDriver d;
		@BeforeEach
		public void launchBrowser() {
			System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\pillainarmada.kannan\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
			d=new ChromeDriver();
			d.get("https://www.saucedemo.com/");
			d.manage().window().maximize();
		}
		@Test
		public void testcase() {
			d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		}
		@Test
		public void testcase2() {
			d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
			
		}
		@Test
		public void testcase3() {
			d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		}
		@AfterEach
		public void driveClosure() {
			d.close();
		}
	 
	}
	 


