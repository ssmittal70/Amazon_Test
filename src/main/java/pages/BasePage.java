package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        handleBotDetectionPageIfPresent(); 
    }

    protected void handleBotDetectionPageIfPresent() {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='Continue shopping']")),
                    ExpectedConditions.presenceOfElementLocated(By.id("twotabsearchtextbox"))
            ));

            WebElement continueBtn = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
            if (continueBtn.isDisplayed()) {
                continueBtn.click();
                System.out.println("Clicked Continue shopping to bypass bot detection.");
            }
        } catch (TimeoutException | NoSuchElementException ignored) {
          
        }
    }
}
