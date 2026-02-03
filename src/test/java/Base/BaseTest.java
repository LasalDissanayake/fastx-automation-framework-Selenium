package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

// Base test class means anology to a Garage
public class BaseTest {

    //Create a Space for a car in the garage but no car yet.Only family members can use the garage car slot
    protected WebDriver driver;

    @BeforeMethod
    public void setup(){
        // Now we are parking a car (chromedriver car brand) in the garage
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/admin");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @AfterMethod
    public void tearDown(){
        // Leaving the garage and closing the car
        if(driver != null){
            driver.quit();
        }
    }

}
