package newPro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;


//@Test(priority = 0)  // verify Page Title
//@Test(priority = 1)  // successful Login
//@Test(priority = 2)  // failed Login WrongPassword
//@Test(priority = 3)  // failed Login Empty Fields

public class TestNGTask {
	
	     WebDriver driver;

	     @BeforeMethod
	     public void setUp() {

	         System.setProperty("webdriver.chrome.driver", "C:\\SeleniumDrivers\\chromedriver.exe");
	         driver = new ChromeDriver();
	         driver.manage().window().maximize();
	         driver.get("https://the-internet.herokuapp.com/login");
	     }

	   
	     @Test(priority = 0)
	     public void verifyPageTitle() {
	         String title = driver.getTitle();
	         Assert.assertTrue(title.contains("The Internet"), "Title does not contain 'The Internet'");
	     }

	     @Test(priority = 1)
	     public void successfulLogin() {
	         driver.findElement(By.id("username")).sendKeys("tomsmith");
	         driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
	         driver.findElement(By.cssSelector("button[type='submit']")).click();

	         WebElement successMsg = driver.findElement(By.id("flash"));
	         Assert.assertTrue(successMsg.getText().contains("You logged into a secure area!"),
	                 "Success message not displayed!");
	     }

	     
	     @Test(priority = 2)
	     public void failedLoginWrongPassword() {
	         driver.findElement(By.id("username")).sendKeys("tomsmith");
	         driver.findElement(By.id("password")).sendKeys("wrongPassword");
	         driver.findElement(By.cssSelector("button[type='submit']")).click();

	         WebElement errorMsg = driver.findElement(By.id("flash"));
	         Assert.assertTrue(errorMsg.getText().contains("Your password is invalid!"),
	                 "Error message not displayed for wrong password!");

	         
	         boolean isDashboardVisible = driver.getPageSource().contains("Secure Area");
	         Assert.assertFalse(isDashboardVisible, "Dashboard should not be visible!");
	     }

	    
	     @Test(priority = 3)
	     public void failedLoginEmptyFields() {
	         driver.findElement(By.id("username")).sendKeys("");
	         driver.findElement(By.id("password")).sendKeys("");
	         driver.findElement(By.cssSelector("button[type='submit']")).click();

	         WebElement errorMsg = driver.findElement(By.id("flash"));
	         Assert.assertTrue(errorMsg.getText().contains("Your username is invalid!"),
	                 "Error message not displayed for empty fields!");
	     }

	     @AfterMethod
	     public void tearDown() {
	         driver.quit();
	     }
	 }

