package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class C05_BasicNavigations {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void testNavigationExample() throws InterruptedException {
        driver.get("https://www.wikipedia.org");
        Thread.sleep(5000);
        driver.get("https://www.google.com");
        Thread.sleep(5000);

        // Navigate back
        driver.navigate().back();
        Thread.sleep(5000);
        assertEquals("Wikipedia", driver.getTitle());

        // Navigate forward
        driver.navigate().forward();
        Thread.sleep(5000);
        assertEquals("Google", driver.getTitle());

        // Refresh the page
        driver.navigate().refresh();
        Thread.sleep(5000);
        assertEquals("Google", driver.getTitle());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}