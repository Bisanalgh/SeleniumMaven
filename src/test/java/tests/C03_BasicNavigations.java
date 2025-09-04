package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class C03_BasicNavigations {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    void testSizeAndPosition() throws InterruptedException {
        driver.get("https://www.bbc.com");
        Thread.sleep(5000);

        driver.manage().window().setSize(new Dimension(800,600));
        Thread.sleep(5000);
        Dimension size = driver.manage().window().getSize();
        assertEquals(800, size.getWidth());
        assertEquals(600, size.getHeight());

        driver.manage().window().setPosition(new Point(100,100));
        Thread.sleep(5000);
        Point position = driver.manage().window().getPosition();
        assertEquals(100, position.getX());
        assertEquals(100, position.getY());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}