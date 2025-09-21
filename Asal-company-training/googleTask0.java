package newPro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

public class googleTask0 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumDrivers\\chromedriver.exe");
        
        WebDriver driver = new ChromeDriver();

        
        try {
            driver.manage().window().maximize();
            driver.get("https://www.google.com");
            
         
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("Selenium Automation");
            searchBox.submit();
            
            
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h3")));
            
           
            List<WebElement> allHeadings = driver.findElements(By.tagName("h3"));
            List<WebElement> validResults = new ArrayList<>();
            

            for (WebElement heading : allHeadings) {
                String text = heading.getText().trim();
               if (!text.isEmpty() && !text.equals("Also searched for") && !text.equals("Related search") && !text.equals("Images for Selenium Automation"))
                {
                    validResults.add(heading);
                }
            }
            
            int resultCount = 0;
            
            for (int i = 0; i < validResults.size() && resultCount < 5; i++) {
                try {
                    WebElement titleElement = validResults.get(i);
                    String title = titleElement.getText();
                    
                    if (title.trim().isEmpty()) continue;
                    
                    String url;
                    try {
                        WebElement linkElement = titleElement.findElement(By.xpath("//div[@id='rso']//h3")); // xpath contain title & url
                        url = linkElement.getAttribute("href");
                    } catch (Exception e) { // for any link element in the try
                        url = "URL not found";
                        
                        
                    }
                    
                    resultCount++;
                    System.out.println("Result " + resultCount + ":");
                    System.out.println("Title: " + title);
                    System.out.println("URL: " + url);
                    
                    if (!title.toLowerCase().contains("selenium")) {
                        System.out.println("WARNING: This title does not contain 'Selenium'");
                    }
                    System.out.println("ــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــــ");
                    
                } catch (Exception e) {
                    System.out.println("Error extracting result " + (i + 1));  // for any result in the loop
                }
            }
            
            if (resultCount < 5) {
                System.out.println("Found only " + resultCount + " results , Could not get 5 results");
            }
        }
            
        
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage()); // for any error maybe happen in large try
            e.printStackTrace();
        }/* finally {
            driver.quit();
        }*/
    }
}