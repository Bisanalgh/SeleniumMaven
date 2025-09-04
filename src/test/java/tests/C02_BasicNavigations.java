package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class C02_BasicNavigations {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void testPageSource() throws InterruptedException {
        driver.get("https://www.selenium.dev");
        Thread.sleep(5000);
        assertTrue(driver.getPageSource().contains("WebDriver"), "Page source did not contain WebDriver");

        driver.get("https://www.python.org");
        Thread.sleep(5000);
        assertTrue(driver.getPageSource().contains("Python"), "Page source did not contain Python");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}