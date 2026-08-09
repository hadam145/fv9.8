import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WebFormTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new FirefoxDriver();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void submitFormShowsConfirmation() throws InterruptedException {
        driver.get(
                "https://www.selenium.dev/selenium/web/web-form.html"
        );

        driver.findElement(By.name("my-text"))
                .sendKeys("Selenium");

        Thread.sleep(10000);

        driver.findElement(By.cssSelector("button"))
                .click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        String message = wait
                .until(d -> d.findElement(By.id("message")))
                .getText();

        assertEquals("Received!", message);
    }
}