package com.adminpanel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class DynamicPage extends BasePage {
    private final By message = By.id("buttonmessage");
    private final By redirectTwoSeconds = By.id("delaygotobounce");
    private final By countdownOnly = By.id("delaynogoto");
    private final By countdown = By.id("javascript_countdown_time");

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    public DynamicPage openDynamicButtons() {
        open("dynamicButtonPath");
        visible(message);
        return this;
    }

    public void clickButtonSequence(List<String> buttonIds) {
        for (String buttonId : buttonIds) {
            By button = By.id(buttonId);
            fluentWaitForVisible(button);
            click(button);
        }
    }

    public String dynamicButtonMessage() {
        return text(message);
    }

    public boolean dynamicInstructionMessageIsVisible() {
        return isDisplayed(message) && !text(message).isBlank();
    }

    public DynamicPage openRedirects() {
        open("redirectPath");
        visible(redirectTwoSeconds);
        return this;
    }

    public boolean redirectLandsOnExpectedPage() {
        click(redirectTwoSeconds);
        waitForUrlContains("redirected");
        return bodyText().contains("Redirected") || driver.getCurrentUrl().contains("redirected");
    }

    public boolean countdownCanRunWithoutRedirect() {
        click(countdownOnly);
        fluentWaitForVisible(countdown);
        return isDisplayed(countdown);
    }

}
