package org.example;

import org.example.pages.MtsMainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EsimNavigationTest {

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
    void checkEsimNavigation() {
        String expectedUrl =
                "https://moskva.mts.ru/personal/sim-to-esim-page";

        mainPage.openEsimPage();

        assertEquals(expectedUrl, mainPage.waitForUrl(expectedUrl));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}