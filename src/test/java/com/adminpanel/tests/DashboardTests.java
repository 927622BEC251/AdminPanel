package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTests extends BaseTest {
    @Test(description = "Verify AdminPanel practice dashboard loads with expected heading")
    public void dashboardHeadingShouldBeVisible() {
        DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver()).openDashboard();
        Assert.assertTrue(dashboardPage.headingText().contains(data.at("/dashboard/titleKeyword").asText()));
    }

    @Test(description = "Verify primary navigation areas are visible on the dashboard")
    public void dashboardPrimaryNavigationShouldBeVisible() {
        DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver()).openDashboard();
        Assert.assertTrue(dashboardPage.primaryNavigationIsVisible());
    }

    @Test(description = "Verify dashboard can navigate to Pages area")
    public void dashboardPagesAreaShouldOpen() {
        DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver()).openDashboard();
        Assert.assertTrue(dashboardPage.canOpenPagesArea());
    }
}
