package Tests;

import Base.BaseTest;
import Pages.Dashboardpage;
import Pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

//LoginTest in a Trip that start from the Garage (No hired driver, Only car)
public class LoginTest extends BaseTest {

    @Test
    public void successfullLogin(){
        //Now we are hiring a driver (loginpage) and gives the key of our car which is parked in the garage (driver)
        LoginPage loginPage = new LoginPage(driver);
        Dashboardpage dashboardpage = new Dashboardpage(driver);

        //Now the driver is driving the car by memorizing the practised steps
        loginPage.enterUsername("Lasal");
        loginPage.enterPassword("LasalMd12345");
        loginPage.clickSignIn();

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains("/dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "URL does not contain /dashboard after login");
        Assert.assertTrue(dashboardpage.isLogoutbuttonDisplayed(), "Logout button is not displayed on the dashboard");


    }
}
