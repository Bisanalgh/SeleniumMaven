package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class C04_BasicNavigations {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void testMultipleNavigation() throws InterruptedException {
        driver.get("https://www.google.com");
        Thread.sleep(5000);
        driver.get("https://www.youtube.com");
        Thread.sleep(5000);
        driver.get("https://www.linkedin.com");
        Thread.sleep(5000);

        assertTrue(driver.getTitle().contains("Google"));
        driver.navigate().back();
        Thread.sleep(5000);
        driver.navigate().back();
        Thread.sleep(5000);
        assertTrue(driver.getCurrentUrl().contains("google.com"));

        driver.navigate().forward();
        Thread.sleep(5000);
        driver.navigate().forward();
        Thread.sleep(5000);
        assertTrue(driver.getCurrentUrl().contains("linkedin.com"));
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}