package com.hclTech.com.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.*;
import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
 
public class Tst{
	WebDriver d;
	@BeforeAll
	public void launchBrowser() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pillainarmada.kannan\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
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
	@AfterAll
	public void driveClosure() {
		d.close();
	}
}

public class TstClnt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tst sc = new Tst();
		sc.launchBrowser();
		sc.testcase();
		sc.testcase2();
		sc.testcase3();
		sc.driveClosure();
	}

}