package com.adminpanel.pages;

import com.adminpanel.config.ConfigReader;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected final WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ConfigReader.timeout());
    }

    public void open(String pathKey) {
        driver.get(ConfigReader.urlFor(pathKey));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> all(By locator) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }

    protected void click(By locator) {
        clickElement(clickable(locator));
    }

    protected void clickElement(WebElement element) {
        scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException exception) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected void selectByValue(By locator, String value) {
        new Select(visible(locator)).selectByValue(value);
    }

    protected void multiSelectByValues(By locator, List<String> values) {
        Select select = new Select(visible(locator));
        select.deselectAll();
        values.forEach(select::selectByValue);
    }

    protected Alert switchToAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    protected void waitForText(By locator, String text) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    protected String text(By locator) {
        return visible(locator).getText();
    }

    protected String value(By locator) {
        return visible(locator).getAttribute("value");
    }

    protected String bodyText() {
        return visible(By.tagName("body")).getText();
    }

    protected boolean isDisplayed(By locator) {
        return visible(locator).isDisplayed();
    }

    protected void scrollIntoView(By locator) {
        scrollIntoView(visible(locator));
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    protected void fluentWaitForVisible(By locator) {
        new FluentWait<>(driver)
                .withTimeout(ConfigReader.timeout().plus(Duration.ofSeconds(10)))
                .pollingEvery(ConfigReader.polling())
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
