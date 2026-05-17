package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.AlertPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {
    @Test(description = "Accept alert and verify alert text")
    public void alertShouldBeAcceptedWithExpectedMessage() {
        AlertPage alertPage = new AlertPage(DriverFactory.getDriver()).openAlerts();
        Assert.assertEquals(alertPage.acceptAlertAndReturnMessage(), data.at("/alerts/alertMessage").asText());
    }

    @Test(description = "Accept alert and verify result explanation")
    public void alertAcceptanceShouldUpdateExplanation() {
        AlertPage alertPage = new AlertPage(DriverFactory.getDriver()).openAlerts();
        alertPage.acceptAlertAndReturnMessage();
        Assert.assertEquals(alertPage.alertExplanationText(), data.at("/alerts/alertExplanation").asText());
    }

    @Test(description = "Accept confirm dialog and verify true result")
    public void confirmShouldReturnTrueWhenAccepted() {
        AlertPage alertPage = new AlertPage(DriverFactory.getDriver()).openAlerts();
        Assert.assertEquals(alertPage.acceptConfirm(), data.at("/alerts/confirmAccepted").asText());
    }

    @Test(description = "Dismiss confirm dialog and verify false result")
    public void confirmShouldReturnFalseWhenDismissed() {
        AlertPage alertPage = new AlertPage(DriverFactory.getDriver()).openAlerts();
        Assert.assertEquals(alertPage.dismissConfirm(), data.at("/alerts/confirmDismissed").asText());
    }

    @Test(description = "Prompt dialog should echo entered text")
    public void promptShouldReturnEnteredText() {
        AlertPage alertPage = new AlertPage(DriverFactory.getDriver()).openAlerts();
        Assert.assertEquals(alertPage.acceptPrompt(data.at("/alerts/promptText").asText()), data.at("/alerts/promptText").asText());
    }
}
