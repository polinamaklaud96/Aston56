package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceSearchTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://moskva.mts.ru/personal");
    }

    @Test
    void checkServiceSearch() {
        WebElement cityButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space(.)='Да, верно']")
                )
        );

        cityButton.click();

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.cssSelector(".tooltip-location__wrapper")
                )
        );

        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector(".header-search__icon")
                )
        );

        searchButton.click();

        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("textarea#mm-web-search-modal-header-input:not([readonly])")
                )
        );

        searchInput.click();
        searchInput.sendKeys("Безлимиты");

        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(.)='Безлимит на такси за границей']")
                )
        );

        assertTrue(result.isDisplayed());
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}