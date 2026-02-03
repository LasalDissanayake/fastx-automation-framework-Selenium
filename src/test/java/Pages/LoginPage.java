package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Page class means anology to a a Driver (Who has No car, No garage, But have a basic knowladge to drive)
public class LoginPage {

    //Create a pocket to put a key (but no key yet) only the driver can use the pocket
    private WebDriver driver;


    //Show the paddles, steering wheel, and the gear shift to the driver by only telling (no car yet)
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By signinButton = By.cssSelector("button[type='submit']");

    // Now we are put the  Learners key to the driver's pocket and telling how to use it
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    // Now we are telling the driver how to use the key to start the car (as Practise)
    public void enterUsername(String username){
        driver.findElement(usernameField).sendKeys(username);
    }
    public void enterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public void clickSignIn(){
        driver.findElement(signinButton).click();
    }
    public void signin(String username, String password){
        enterUsername(username);
        enterPassword(password);
        clickSignIn();
    }

}
