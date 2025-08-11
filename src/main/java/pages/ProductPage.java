package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        try {
            driver.findElement(By.xpath("(//*[contains(@name, 'submit.add-to-cart')])[2]")).click();   
            Thread.sleep(2000);
     
        
        } catch (Exception e) {
            System.out.println("Add to Cart button not found.");
        }
    }
}
