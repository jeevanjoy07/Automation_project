package page_package;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_page {

    WebDriver driver;
    WebDriverWait wait;

    public Login_page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // 🔹 LOGIN LINK
    By loginlink = By.xpath("//*[@id='header-bar']/ul[2]/li[1]/a");

    // 🔹 LOGIN LOCATORS
    By email = By.xpath("//*[@id='username']");
    By password = By.xpath("//*[@id='password']");
    By signinbtn = By.xpath("//*[@id='register']/div[5]/button");

    // 🔹 METHODS
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginlink)).click();
    }

    public void setUsername(String mail) {
        WebElement emailField =
                wait.until(ExpectedConditions.elementToBeClickable(email));
        emailField.clear();
        emailField.sendKeys(mail);
    }

    public void setPassword(String pwd) {
        WebElement pwdField =
                wait.until(ExpectedConditions.elementToBeClickable(password));
        pwdField.clear();
        pwdField.sendKeys(pwd);
    }

    public void clicksignin() {
        wait.until(ExpectedConditions.elementToBeClickable(signinbtn)).click();
    }
}
