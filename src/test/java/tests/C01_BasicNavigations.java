package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class C01_BasicNavigations {

    static WebDriver driver;

    @BeforeEach
    void setUp() {
        // Launch Chrome browser and maximize
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void navigateWikipediaAndGoogle() throws InterruptedException {
        // Navigate to Wikipedia
        driver.get("https://www.wikipedia.org");
        Thread.sleep(5000); // wait 5 seconds
        assertEquals("Wikipedia", driver.getTitle(), "Title did not match for Wikipedia");

        // Navigate to Google
        driver.get("https://www.google.com");
        Thread.sleep(5000); // wait 5 seconds
        assertEquals("Google", driver.getTitle(), "Title did not match for Google");

        // Navigate back
        driver.navigate().back();
        Thread.sleep(5000); // wait 5 seconds
        assertEquals("Wikipedia", driver.getTitle(), "Title did not match after navigating back");

        // Navigate forward
        driver.navigate().forward();
        Thread.sleep(5000); // wait 5 seconds
        assertEquals("Google", driver.getTitle(), "Title did not match after navigating forward");

        // Refresh and assert title
        driver.navigate().refresh();
        Thread.sleep(5000); // wait 5 seconds
        Assertions.assertTrue(driver.getTitle().contains("Google"), "Title did not contain Google after refresh");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}