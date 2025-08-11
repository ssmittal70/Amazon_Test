package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.*;
import utils.ConfigReader;
import utils.ExtentManager;
import com.aventstack.extentreports.*;

import java.time.Duration;

public class AmazonTest {

    WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;
    SearchResultsPage searchResultsPage;
    ProductPage productPage;
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        ConfigReader.loadProperties();
        extent = ExtentManager.getExtentReports();
    }

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(ConfigReader.get("amazon.url"));
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);
    }

    @Test(priority = 1)
    public void login() {
        test = extent.createTest("Login to Amazon");
        homePage.goToLogin();
        loginPage.login(ConfigReader.get("amazon.email"), ConfigReader.get("amazon.password"));
        test.pass("Login step executed");
    }

    @Test(priority = 2)
    public void searchAndAddToCart() {
        test = extent.createTest("Search iPhone 15 and Add to Cart");
        homePage.search("iPhone 15");
        searchResultsPage.clickFirstProduct();
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }
        productPage.addToCart();
        test.pass("Product added to cart");
    }

    @Test(priority = 3)
    public void navigateToCart() {
        test = extent.createTest("Navigate to Cart");
        homePage.goToCart();
        test.pass("Cart opened successfully");
        
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @AfterSuite
    public void afterSuite() {
        extent.flush();
    }
}
