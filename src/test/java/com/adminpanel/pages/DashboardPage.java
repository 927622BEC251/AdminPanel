package com.adminpanel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private final By heading = By.cssSelector("main h1");
    private final By pagesLink = By.linkText("Pages");
    private final By appsLink = By.linkText("Apps");
    private final By challengesLink = By.linkText("Challenges");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public DashboardPage openDashboard() {
        open("dashboardPath");
        return this;
    }

    public String headingText() {
        return text(heading);
    }

    public boolean primaryNavigationIsVisible() {
        return isDisplayed(pagesLink) && isDisplayed(appsLink) && isDisplayed(challengesLink);
    }

    public boolean canOpenPagesArea() {
        click(pagesLink);
        return bodyText().contains("Pages for Testing and Automating");
    }
}
