package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Dashboardpage {

    private WebDriver driver;

    private By signoutButton = By.xpath("//button[normalize-space()='Sign Out']");


    public Dashboardpage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLogoutbuttonDisplayed(){
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(signoutButton)).isDisplayed();
    }
}
