package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class TopMenuTest extends BaseTest {

    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);

    }

    @Test
    public void userShouldNavigateToComputerPageSuccessfully() {
        driver.findElement(By.linkText("Computers")).click();
        String expected = "Computers";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void userShouldNavigateToElectronicsPageSuccessfully() {
        driver.findElement(By.linkText("Electronics")).click();
        String expected = "Electronics";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void userShouldNavigateToApparelAndShoesPageSuccessfully() {
        driver.findElement(By.linkText("Apparel & Shoes")).click();
        String expected = "Apparel & Shoes";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void userShouldNavigateToDigitalDownloadsPageSuccessfully() {
        driver.findElement(By.linkText("Digital downloads")).click();
        String expected = "Digital downloads";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void userShouldNavigateToBooksPageSuccessfully() {
        driver.findElement(By.linkText("Books")).click();
        String expected = "Books";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);

    }

    @Test
    public void userShouldNavigateToJewelryPageSuccessfully() {
        driver.findElement(By.linkText("Jewelry")).click();
        String expected = "Jewelry";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);

    }

    @Test
    public void userShouldNavigateToJGiftCardsPageSuccessfully() {
        driver.findElement(By.linkText("Gift Cards")).click();
        String expected = "Gift Cards";
        String actual = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals(expected, actual);

    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}

