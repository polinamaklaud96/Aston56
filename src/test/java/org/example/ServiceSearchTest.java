package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.example.pages.MtsMainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Поиск услуг МТС")
public class ServiceSearchTest {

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
    @DisplayName("Проверка поиска услуги МТС")
    @Description("Вводим в строку поиска «Безлимиты» и проверяем наличие услуги «Безлимит на такси за границей»")
    void checkServiceSearch() {
        mainPage.confirmCity();
        mainPage.searchService("Безлимиты");

        assertTrue(mainPage.isServiceDisplayed("Безлимит на такси за границей"));
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}