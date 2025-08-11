package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage extends BasePage {

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void clickFirstProduct() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            // Wait for at least one result
            List<WebElement> results = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@data-component-type,'s-search-result')]")
            ));

            for (WebElement result : results) {
                try {
                    // Try multiple dynamic patterns
                    WebElement link = result.findElement(By.xpath(".//a[contains(@class, 'a-link-normal') and contains(@href, '/dp/')]"));
                    if (link.isDisplayed()) {
                        link.click();
                        return;
                    }
                } catch (Exception ignored) {}
            }

            throw new RuntimeException("No clickable product link found.");

        } catch (Exception e) {
            System.out.println("Failed to click first product: " + e.getMessage());
        }
    }

}
