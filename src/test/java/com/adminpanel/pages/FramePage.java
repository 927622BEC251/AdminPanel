package com.adminpanel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage extends BasePage {
    private final By heading = By.cssSelector("main h1");
    private final By iframe = By.cssSelector("iframe");
    private final By listItems = By.cssSelector("li, h1, p");
    private final By body = By.tagName("body");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public FramePage openIframes() {
        open("iframePath");
        visible(heading);
        return this;
    }

    public boolean switchToFirstIframeAndReadContent() {
        driver.switchTo().frame(visible(iframe));
        boolean contentVisible = !text(body).isBlank();
        driver.switchTo().defaultContent();
        return contentVisible;
    }

    public boolean iframeContainsAnyListOrText() {
        driver.switchTo().frame(visible(iframe));
        boolean hasContent = !all(listItems).isEmpty();
        driver.switchTo().defaultContent();
        return hasContent;
    }

    public boolean defaultContentStillAccessible() {
        driver.switchTo().defaultContent();
        return isDisplayed(heading);
    }

    public String mainHeadingText() {
        return text(heading);
    }
}
