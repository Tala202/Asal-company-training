package newPro;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class MyTask {
    
    private static WebDriver driver;
    private static WebDriverWait wait;
    
    
    
    public static void main(String[] args) {
        setupDriver();
        testCase1_ValidLogin();
        testCase2_InvalidPassword();
        testCase3_InvalidEmail();
       
        System.out.println("All tests are finished");
    }
    
    private static void setupDriver() {
        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumDrivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //impelicit 
    }
    
  
    private static void performLogin(String email, String password) {
      
        driver.get("https://www.saucedemo.com");
        WebElement emailField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("user-name"))); //explesit
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.name("login-button"));
        
        emailField.clear();
        passwordField.clear();
        
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        loginButton.click();
    }
    
   
    private static void testCase1_ValidLogin() {
        System.out.println(" Test Case 1: Valid Email & Valid Password");
       
        try {
            String validEmail = "standard_user";
            String validPassword = "secret_sauce";
            
            performLogin(validEmail, validPassword);
            
            System.out.println("Correct data entered");
            System.out.println(" email " + validEmail);
            System.out.println("  password " + validPassword);
            
            wait.until(ExpectedConditions.urlContains("saucedemo.com/home"));
            System.out.println("Test Case 1 Completed");
            
        } catch (Exception e) {
            System.out.println("error in Test Case 1: " + e.getMessage());
        }
        
        System.out.println("\n");
    }
   
    
    private static void testCase2_InvalidPassword() {
        System.out.println("Test Case 2: Valid Email & Invalid Password");
        System.out.println("___________________________________________");
        
        try {
            String validEmail = "locked_out_user";
            String invalidPassword = "pass123#32";
            
            performLogin(validEmail, invalidPassword);
            
            System.out.println("Data has been entered:");
            System.out.println(" email " + validEmail + " valid ");
            System.out.println(" password " + invalidPassword + " invalid ");
            
            wait.until(ExpectedConditions.urlContains("saucedemo.com/home"));
            System.out.println("Test Case 2 Completed");
            
        } catch (Exception e) {
            System.out.println("error in Test Case 2: " + e.getMessage());
        }
        
        System.out.println("\n");
    }
    
   
    private static void testCase3_InvalidEmail() {
        System.out.println(" Test Case 3: Invalid Email & Valid Password");
        System.out.println("____________________________________________");
        
        try {
            String invalidEmail = "tala@gmail.com";
            String validPassword = "secret_sauce";
            
            performLogin(invalidEmail, validPassword);
            
            System.out.println("Data has been entered:");
            System.out.println(" email  " + invalidEmail + " invalid");
            System.out.println(" password " + validPassword + " valid");
            
            wait.until(ExpectedConditions.urlContains("saucedemo.com/home"));
            System.out.println(" Test Case 3 Completed");
            
        } catch (Exception e) {
            System.out.println("error in Test Case 3: " + e.getMessage());
        }
        
        System.out.println("\n");
    }
}



/*
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.Scanner;

public class MyTaske {
   
	
    static By emailField = By.id("email");
    static By passwordField = By.id("pass");
    static By loginButton = By.name("login");
    
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumDrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        Scanner scanner = new Scanner(System.in);
        
        try {
            driver.get("https://www.facebook.com");
            
            System.out.print("Enter email:");
            String email = scanner.nextLine();
            
            System.out.print("Enter password:");
            String password = scanner.nextLine();
            
            System.out.print("Enter test case name: ");
            String testName = scanner.nextLine();
            
            
            loginTest(driver, email, password, testName);
            
        } catch (Exception e) {
            System.out.println("TEST ERROR: " + e.getMessage());
        } finally {
            System.out.println("\nPress Enter to exit...");
            scanner.nextLine();
            driver.quit();
            scanner.close();
        }
    }
    
    public static void loginTest(WebDriver driver, String email, String password, String testName) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        
        try {
         
            driver.findElement(emailField).clear();
            driver.findElement(passwordField).clear();
            driver.findElement(emailField).sendKeys(email);
            driver.findElement(passwordField).sendKeys(password);
            driver.findElement(loginButton).click();
            
       
            wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("Facebook - log in or sign up")));
       
            
            String currentUrl = driver.getCurrentUrl();
            String pageTitle = driver.getTitle();
            
            if (currentUrl.contains("facebook.com/home") || 
                pageTitle.toLowerCase().contains("feed") || 
                pageTitle.toLowerCase().contains("home")) {
                System.out.println("PASS - " + testName);
            } else if (currentUrl.contains("login") || 
                      driver.findElements(By.cssSelector("[data-testid='error_message']")).size() > 0) {
                System.out.println("FAIL - " + testName);
            } else {
                System.out.println("UNKNOWN - " + testName);
            }
            
        } catch (Exception e) {
            System.out.println("ERROR - " + testName + ": " + e.getMessage());
        }
    }
   
}*/