package com.TestCase;

import java.time.Duration;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
 public static WebDriver driver;
 private static final Logger logger = LogManager.getLogger(BaseClass.class);
 
 @BeforeClass
 public void setUp() {
	 driver= new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 logger.info("brower launch");
 }
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
}
