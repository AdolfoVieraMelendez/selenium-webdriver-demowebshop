package HomePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest {

    @Test
    void verifyTitle() {
        String baseUrl = "https://demowebshop.tricentis.com/";
        WebDriver driver = new ChromeDriver();
        driver.get(baseUrl);
        String pageTitle = driver.getTitle();
        Assert.assertEquals(pageTitle, "Demo Web Shop");
        driver.close();
    }
}
