package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class C07_Assertions {

    @Test
    void assertEqualsTest() {
        String actualData = "John";
        String expectedData = "John";
        assertEquals(expectedData, actualData, "Names did not match!");
    }

    @Test
    void assertTrueTest() {
        String table = """
                First Name: Raymon
                Last Name: Wolf
                Date of Birth: 2000-05-15
                """;
        assertTrue(table.contains("Wolf"), "Table does not contain Wolf!");
    }

    @Test
    void assertFalseTest() {
        String table = """
                First Name: Raymon
                Last Name: Wolf
                Date of Birth: 2000-05-15
                """;
        assertFalse(table.contains("John"), "Table contains John");
    }

    String name;

    @Test
    void assertNullTest() {
        assertNull(name, "Name is not null!");
    }
}