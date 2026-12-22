package org.example;

import org.example.pages.MtsMainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceIconsTest {

    private WebDriver driver;
    private MtsMainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MtsMainPage(driver);
        mainPage.open();
    }

    @Test
    void checkServiceIcons() {
        assertEquals(6, mainPage.getServiceCardsCount());
        assertTrue(mainPage.areServiceIconsDisplayed());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}