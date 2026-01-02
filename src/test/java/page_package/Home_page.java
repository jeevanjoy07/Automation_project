package page_package;

import java.time.Duration;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home_page {

    WebDriver driver;
    WebDriverWait wait;

    public Home_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Search bar
    @FindBy(xpath = "//*[@id='header-bar']/div[2]/div/div[1]/form/input[1]")
    WebElement searchBar;

    // Book name
    @FindBy(xpath = "//*[@id='searchResults']/ul/li/div/div[1]/div/h3/a")
    WebElement bookName;

    // Star rating
    @FindBy(xpath = "//*[@id='starRatingSection']/div/label[3]")
    WebElement starRating;

    // Write review icon
    @FindBy(xpath = "//*[@id='read-options']/div[3]/div[2]/a/img")
    WebElement writeReviewIcon;

    // Search book
    public void searchBook(String bookNameText) {
        wait.until(ExpectedConditions.visibilityOf(searchBar));
        searchBar.clear();
        searchBar.sendKeys(bookNameText);
        searchBar.sendKeys(Keys.ENTER);
    }

    // Click book
    public void clickBookName() {
        wait.until(ExpectedConditions.elementToBeClickable(bookName)).click();
    }

    // Click star rating
    public void clickStarRating() {
        wait.until(ExpectedConditions.elementToBeClickable(starRating)).click();
    }

    // Write review (SIMPLE FIX)
    public void writeReview(String reviewText) {

        // Click write review icon
        wait.until(ExpectedConditions.elementToBeClickable(writeReviewIcon)).click();

        // Locate textarea
        By noteArea = By.xpath("(//textarea[@name='notes'])[2]");
        WebElement textArea =
                wait.until(ExpectedConditions.visibilityOfElementLocated(noteArea));

        // Focus textarea
        textArea.click();

        // Clear existing text
        textArea.sendKeys(Keys.CONTROL + "a");
        textArea.sendKeys(Keys.DELETE);

        // Enter review
        textArea.sendKeys(reviewText);

        // Click Save
        By saveBtn = By.xpath(
            "(//button[text()='Save Note'])[2]"
        );
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
    }

    // Take screenshot
    public void screenshot() throws IOException {

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(
            "C:\\Users\\jeevan\\OneDrive\\Desktop\\selenieum\\screenshots\\review.png"
        );

        FileHandler.copy(src, dest);
    }
}
