package hclTech.com.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class Swag_20_test {
	WebDriver driver;
	@BeforeSuite(groups= {"smoke","sanity","regression"})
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
	   @Test//(groups= {"smoke"})
	   public void test01_enterUsername() {
	       WebElement username = driver.findElement(By.id("user-name"));
	       username.sendKeys("standard_user");
	       System.out.println("Entered username.");
	   }
	    @Test//(groups= {"smoke"})
	   public void test02_enterPassword() {
	       WebElement password = driver.findElement(By.id("password"));
	       password.sendKeys("secret_sauce");
	       System.out.println("Entered password.");
	   }
	   @Test//(groups= {"smoke"})
	   public void test03_clickLoginButton() throws InterruptedException {
	       WebElement loginBtn =driver.findElement(By.id("login-button"));
	       Thread.sleep(3000);
	       loginBtn.click();
	       System.out.println("Clicked Login button.");
	   }
	   @Test
	   public void test04_verifyHomePage() {
	       boolean onHome = driver.getPageSource().contains("Products");
	       System.out.println(onHome ? "On Products page." : " Not on Products page.");
	   }
	   @Test
	   public void test05_addItemToCart() throws InterruptedException {
	       WebElement addBtn = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
	       Thread.sleep(3000);
	       addBtn.click();
	       System.out.println("Item added to cart.");
	   }
	   @Test
	   public void test06_openCart() {
	       WebElement cartIcon = driver.findElement(By.className("shopping_cart_link"));
	       cartIcon.click();
	       System.out.println("Opened cart.");
	   }
	   @Test
	   public void test07_verifyItemInCart() {
	       boolean itemPresent = driver.getPageSource().contains("Sauce Labs Backpack");
	       System.out.println(itemPresent ? "Item found in cart." : " Item missing in cart.");
	   }
	   @Test
	   public void test08_clickCheckout() {
	       WebElement checkoutBtn = driver.findElement(By.id("checkout"));
	       checkoutBtn.click();
	       System.out.println("Clicked Checkout.");
	   }
	   @Test
	   public void test09_enterCheckoutInfo() throws InterruptedException {
	       driver.findElement(By.id("first-name")).sendKeys("John");
	       driver.findElement(By.id("last-name")).sendKeys("Doe");
	       driver.findElement(By.id("postal-code")).sendKeys("12345");
	       Thread.sleep(3000);
	       driver.findElement(By.id("continue")).click();
	       System.out.println("Entered checkout info.");
	   }
	   @Test
	   public void test10_logout() {
	       driver.findElement(By.id("react-burger-menu-btn")).click();
	       try {
	           Thread.sleep(1000); // wait for menu
	       } catch (InterruptedException e) {}
	       driver.findElement(By.id("logout_sidebar_link")).click();
	       System.out.println("Logged out.");
	   }
	   @AfterClass
	   public void closeBrowser() {
	       driver.quit();
	       System.out.println("Browser closed.");
	   }
	}

