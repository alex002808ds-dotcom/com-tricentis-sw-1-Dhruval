package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class RegisterTest extends BaseTest {


    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);

    }

    @Test
    public void userShouldNavigateToRegisterPageSuccessfully() {
        driver.findElement(By.linkText("Register")).click();
        String expected = "Register";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void userShouldRegisterAccountSuccessfully() {
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Dhruv");
        driver.findElement(By.id("LastName")).sendKeys("Soni");
        driver.findElement(By.id("Email")).sendKeys("dhruvalsoni2808" + System.currentTimeMillis() + "@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("280828");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("280828");
        driver.findElement(By.id("register-button")).click();

        String expected = "Your registration completed";
        String actual = driver.findElement(By.xpath("//div[@class='result']")).getText();
        Assert.assertEquals(expected, actual);
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}















