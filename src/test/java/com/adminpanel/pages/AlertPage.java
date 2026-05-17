package com.adminpanel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {
    private final By alertButton = By.id("alertexamples");
    private final By alertExplanation = By.id("alertexplanation");
    private final By confirmButton = By.id("confirmexample");
    private final By confirmReturn = By.id("confirmreturn");
    private final By promptButton = By.id("promptexample");
    private final By promptReturn = By.id("promptreturn");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public AlertPage openAlerts() {
        open("alertPath");
        visible(alertButton);
        return this;
    }

    public String acceptAlertAndReturnMessage() {
        click(alertButton);
        String message = switchToAlert().getText();
        switchToAlert().accept();
        return message;
    }

    public String alertExplanationText() {
        return text(alertExplanation);
    }

    public String acceptConfirm() {
        click(confirmButton);
        switchToAlert().accept();
        waitForText(confirmReturn, "true");
        return text(confirmReturn);
    }

    public String dismissConfirm() {
        click(confirmButton);
        switchToAlert().dismiss();
        waitForText(confirmReturn, "false");
        return text(confirmReturn);
    }

    public String acceptPrompt(String promptText) {
        click(promptButton);
        var alert = switchToAlert();
        alert.sendKeys(promptText);
        alert.accept();
        waitForText(promptReturn, promptText);
        return text(promptReturn);
    }

    public String dismissPrompt() {
        click(promptButton);
        switchToAlert().dismiss();
        waitForText(promptReturn, "null");
        return text(promptReturn);
    }
}
