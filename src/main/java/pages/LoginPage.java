package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private WebDriverWait wait;

    // Dynamic locators
    private By emailField = By.xpath("//input[contains(@id,'ap_email')]");
    private By continueButton = By.xpath("//input[@type='submit' and contains(@aria-labelledby, 'continue-announce')]"); 
    private By passwordField = By.xpath("//input[contains(@id,'ap_password')]");
    private By signInButton = By.xpath("//input[contains(@id,'signInSubmit')]");

    public LoginPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String email, String password) {
        try {
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
            emailInput.clear();
            emailInput.sendKeys(email);

            WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            continueBtn.click();

            WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
            passwordInput.clear();
            passwordInput.sendKeys(password);

            WebElement signInBtn = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
            signInBtn.click();
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }
}
