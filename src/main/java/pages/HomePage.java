package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage extends BasePage {

    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Dynamic locators
    private By signInLink = By.xpath("//*[contains(@id, 'nav-link-accountList-nav-line-1')]");
    private By dropdownSignInBtn = By.xpath("//div[@id='nav-flyout-ya-signin']//a[@class='nav-action-signin-button']");
    private By searchBox = By.xpath("//input[contains(@id, 'twotabsearchtextbox')]");
 //   private By searchButton = By.xpath("//input[contains(@id, 'nav-search-submit-button')]");
    private By continueShoppingBtn = By.xpath("//button[normalize-space()='Continue shopping']");

    //  locator for "Cart" button inside side panel (after "Add to cart")
    private By sideCartButton = By.xpath("//*[contains(@class, 'a-button a-button-primary attach-button-large attach-primary-cart-button')]");

    //  handle bot-detection "Continue shopping" page
    public void bypassBotDetectionIfPresent() {
        try {
            WebElement continueBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(continueShoppingBtn));
            if (continueBtn.isDisplayed()) {
                continueBtn.click();
                System.out.println("Clicked 'Continue shopping' to bypass bot detection.");
            }
        } catch (TimeoutException e) {
            // No bot page, proceed
        } catch (Exception e) {
            System.out.println("Unexpected error during bot page check: " + e.getMessage());
        }
    }

    public void goToLogin() {
        try {
            bypassBotDetectionIfPresent();

            WebElement signInHoverArea = wait.until(ExpectedConditions.visibilityOfElementLocated(signInLink));
            Actions actions = new Actions(driver);
            actions.moveToElement(signInHoverArea).perform();

            WebElement signInButton = wait.until(ExpectedConditions.elementToBeClickable(dropdownSignInBtn));
            signInButton.click();

            By emailField = By.xpath("//input[contains(@id,'ap_email')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));

            System.out.println("Login page loaded successfully.");
        } catch (TimeoutException e) {
            System.out.println("Login failed: Element not clickable or email field not visible - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error in goToLogin: " + e.getMessage());
        }
    }

    public void search(String keyword) {
        try {
            bypassBotDetectionIfPresent();

            if (!driver.getCurrentUrl().contains("amazon.in")) {
                driver.get("https://www.amazon.in");
            }

            WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));
            wait.until(ExpectedConditions.elementToBeClickable(searchInput));

            searchInput.clear();
            searchInput.sendKeys(keyword);
            searchInput.sendKeys(Keys.ENTER);

            System.out.println("Search triggered for: " + keyword);
        } catch (Exception e) {
            System.out.println("Search failed: " + e.getMessage());
        }
    }

    public void goToCart() {
        try {
            // Wait for the Cart button in the side panel to appear
            WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(sideCartButton));
            cart.click();
            Thread.sleep(2000);
            System.out.println("Clicked on side panel Cart button.");
        }  catch (Exception e) {
            System.out.println("Unable to go to cart: " + e.getMessage());
        }
    }
}
