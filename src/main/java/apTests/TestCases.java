
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        // driver.get("https://www.google.com");
        driver.get("https://www.amazon.in/ref=nav_logo");
        String url=driver.getCurrentUrl();
        if(url.contains("amazon"))
        {
            System.out.println("Test case passed!");
        }else{
            System.out.println("Test case failed!");
        }
        System.out.println("end Test case: testCase01--------------");
    }
    
    public void testCase02() {
        System.out.println("Start Test case: testCase02");

        // driver.get("https://www.amazon.in");
        // Thread.sleep(2000);
        WebElement searchbar=driver.findElement(By.id("twotabsearchtextbox"));
        searchbar.sendKeys("laptop");
        WebElement searchbutton=driver.findElement(By.id("nav-search-submit-button"));
        searchbutton.click();
        // Thread.sleep(3000);
        WebElement productdesc=driver.findElement(By.xpath("//*[@id='search']/div[1]/div[1]/div/span[1]/div[1]/div[5]/div/div/span/div/div/div/div[2]/div/div/div[1]/h2/a"));
        String producttext=productdesc.getText();

        System.out.println("Product description : "+producttext);

        if(producttext.toLowerCase().contains("laptop")){
            System.out.println("Test case passed!");
        }else{
            System.out.println("Test case failed!");
        }
        System.out.println("End Test case: Testcase02---------------");
    }

    public void testCase03(){
        System.out.println("Start Test case: 3");
        // driver.get("https://www.amazon.in");
        WebElement Electronics=driver.findElement(By.xpath("//*[@id=\"nav-xshop\"]/a[9]"));
        boolean display=Electronics.isDisplayed();
        System.out.println("Electronics is displayed :"+display);
        Electronics.click();

        System.out.println("URL :"+driver.getCurrentUrl());

        String Url=driver.getCurrentUrl();
        if(Url.contains("electronics")){
            System.out.println("Test case Passed!");
        }else{
            System.out.println("Test case failed!");
        }
        System.out.println("End Test case: Testcase03");
    }

}

