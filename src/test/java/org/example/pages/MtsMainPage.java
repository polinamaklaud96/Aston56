package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MtsMainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By sectionTitle = By.xpath("//h2[contains(., 'Самое нужное')]");
    private By serviceSection = By.xpath("//h2[contains(., 'Самое нужное')]/ancestor::section[1]");
    private By serviceCards = By.cssSelector("div.mm-web-category-card");
    private By cardTitle = By.tagName("h4");
    private By downloadIcon = By.cssSelector("mm-web-badge-icon img");
    private By serviceIcon = By.cssSelector("mm-web-image picture img");

    private By esimCard = By.xpath(
            "//h2[contains(., 'Самое нужное')]" +
                    "/ancestor::section[contains(@class, 'mm-web-categories')][1]" +
                    "//h4[contains(., 'Перейти') and contains(., 'eSIM')]"
    );

    private By cityButton = By.xpath("//button[normalize-space(.)='Да, верно']");
    private By cityTooltip = By.cssSelector(".tooltip-location__wrapper");
    private By searchButton = By.cssSelector(".header-search__icon");
    private By searchInput = By.cssSelector("textarea#mm-web-search-modal-header-input:not([readonly])");

    public MtsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void open() {
        driver.get("https://moskva.mts.ru/personal");
    }

    public String getSectionTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sectionTitle)
        ).getText();
    }

    private List<WebElement> getServiceCards() {
        WebElement section = wait.until(
                ExpectedConditions.visibilityOfElementLocated(serviceSection)
        );

        return section.findElements(serviceCards);
    }

    public int getServiceCardsCount() {
        return getServiceCards().size();
    }

    public boolean areServiceIconsDisplayed() {
        for (WebElement card : getServiceCards()) {
            String title = card.findElement(cardTitle).getText();

            WebElement icon;

            if (title.contains("Скачать")) {
                icon = card.findElement(downloadIcon);
            } else {
                icon = card.findElement(serviceIcon);
            }

            new Actions(driver).scrollToElement(card).perform();
            wait.until(ExpectedConditions.visibilityOf(icon));

            if (!icon.isDisplayed()) {
                return false;
            }
        }

        return true;
    }

    public void openEsimPage() {
        String originalWindow = driver.getWindowHandle();

        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(esimCard)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                card
        );

        card.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String waitForUrl(String expectedUrl) {
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        return driver.getCurrentUrl();
    }

    public void confirmCity() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cityButton)
        ).click();

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(cityTooltip)
        );
    }

    public void searchService(String query) {
        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput)
        );

        input.click();
        input.sendKeys(query);
    }

    public boolean isServiceDisplayed(String serviceName) {
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space(.)='" + serviceName + "']")
                )
        );

        return result.isDisplayed();
    }
}