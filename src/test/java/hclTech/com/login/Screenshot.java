package hclTech.com.login;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
 
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;


public class Screenshot {
	 
	    WebDriver driver;
	 
	    // Method to take screenshot with timestamp
	    public void takeScreenshot(String fileName) {
	        try {
	            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            File destDir = new File("C:\\Users\\pillainarmada.kannan\\Downloads\\Screenshot");
	            destDir.mkdirs(); // Create directory if it doesn't exist
	            File destFile = new File(destDir, fileName + "_" + timestamp + ".png");
	            FileHandler.copy(srcFile, destFile);
	            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
	        } catch (Exception e) {
	            System.out.println("Failed to capture screenshot: " + e.getMessage());
	        }
	    }
	 
	    @BeforeMethod
	    public void setUp() {
	    	System.setProperty("webdriver.edge.driver", "C:\\Users\\pillainarmada.kannan\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	        driver = new EdgeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com");
	        System.out.println("Browser launched and navigated to login page.");
	    }
	 
	    @Test
	    public void login1() throws InterruptedException {
	        driver.findElement(By.id("user-name")).clear();
	        driver.findElement(By.id("password")).clear();
	        driver.findElement(By.id("user-name")).sendKeys("invalid_user");
	        driver.findElement(By.id("password")).sendKeys("invalid_pass");
	        driver.findElement(By.id("login-button")).click();
	        Thread.sleep(1000);
	        takeScreenshot("InvalidLogin");
	    }
	 
	    @Test
	    public void login2() throws InterruptedException {
	        driver.findElement(By.id("user-name")).clear();
	        driver.findElement(By.id("password")).clear();
	        driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();
	        Thread.sleep(1000);
	        takeScreenshot("ValidLogin");
	    }
	 
	    void tearDown() {
	        driver.quit();
	    }
	}
	 
	 
	 