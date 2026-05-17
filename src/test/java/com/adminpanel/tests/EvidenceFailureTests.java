package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.AlertPage;
import com.adminpanel.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EvidenceFailureTests extends BaseTest {
    @Test(description = "Intentional failure to prove screenshot capture and report failure styling")
    public void intentionalDashboardTitleFailureForScreenshotEvidence() {
        DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver()).openDashboard();
        Assert.assertEquals(dashboardPage.headingText(), data.at("/intentionalFailures/wrongDashboardTitle").asText());
    }

    @Test(description = "Intentional failure to prove prompt screenshot attachment in ExtentReports")
    public void intentionalPromptFailureForScreenshotEvidence() {
        AlertPage alertPage = new AlertPage(DriverFactory.getDriver()).openAlerts();
        String actual = alertPage.acceptPrompt(data.at("/alerts/promptText").asText());
        Assert.assertEquals(actual, data.at("/intentionalFailures/wrongPromptResult").asText());
    }
}
