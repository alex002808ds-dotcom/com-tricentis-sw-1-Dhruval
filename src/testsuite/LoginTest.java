package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class LoginTest extends BaseTest {

    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);

    }

    @Test
    public void userShouldNavigateToLoginPageSuccessfully() {
        driver.findElement(By.linkText("log in")).click();
        String expectedText = "Welcome, Please Sign In!";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expectedText, actualText);
    }

    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("dhruvalsoni2808@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("280828");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        String expectedText = "Welcome to our store";
        String actualText = driver.findElement(By.xpath("//h2")).getText();
        Assert.assertEquals(expectedText, actualText);
    }

    @Test
    public void verifyTheErrorMessage() {
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("wrong@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("wrongpass");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        String expectedMessage = "Login was unsuccessful. Please correct the errors and try again.\n" + "No customer account found";
        String actualMessage = driver.findElement(By.xpath("//div[@class='validation-summary-errors']")).getText();
        Assert.assertEquals(expectedMessage, actualMessage);
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}
