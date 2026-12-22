package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServiceIconsTest {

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
    void checkServiceIcons() {
        WebElement section = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(., 'Самое нужное')]/ancestor::section[1]")
                )
        );

        List<WebElement> cards = section.findElements(
                By.cssSelector("div.mm-web-category-card")
        );

        assertEquals(6, cards.size());

        for (WebElement card : cards) {
            String title = card.findElement(By.tagName("h4")).getText();

            WebElement icon;

            if (title.contains("Скачать")) {
                icon = card.findElement(
                        By.cssSelector("mm-web-badge-icon img")
                );

            }

            else {
                icon = card.findElement(
                        By.cssSelector("mm-web-image picture img")
                );
            }

            new Actions(driver).scrollToElement(card).perform();
            wait.until(ExpectedConditions.visibilityOf(icon));

            assertTrue(icon.isDisplayed());
        }
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
