package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_package.Login_page;
import page_package.Home_page;

public class Base_class {

    public static WebDriver driver;
    public Login_page loginobj;
    public Home_page homeobj;

    @BeforeTest
    public void setup() {

        ChromeOptions option = new ChromeOptions();
        driver = new ChromeDriver(option);
        driver.manage().window().maximize();

        // Open site
        driver.get("https://openlibrary.org/account/login");
    }

    @BeforeMethod
    public void objmethod() {
        loginobj = new Login_page(driver);
        homeobj  = new Home_page(driver);
    }
}
