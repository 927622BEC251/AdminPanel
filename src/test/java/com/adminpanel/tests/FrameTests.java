package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.FramePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FrameTests extends BaseTest {
    @Test(description = "Switch to iframe and verify text content is readable")
    public void firstIframeContentShouldBeReadable() {
        FramePage framePage = new FramePage(DriverFactory.getDriver()).openIframes();
        Assert.assertTrue(framePage.switchToFirstIframeAndReadContent());
    }

    @Test(description = "Verify iframe has accessible list or text content")
    public void iframeShouldExposeNestedContent() {
        FramePage framePage = new FramePage(DriverFactory.getDriver()).openIframes();
        Assert.assertTrue(framePage.iframeContainsAnyListOrText());
    }

    @Test(description = "Switch back to default content and verify main page remains accessible")
    public void defaultContentShouldRemainAccessibleAfterFrameSwitch() {
        FramePage framePage = new FramePage(DriverFactory.getDriver()).openIframes();
        framePage.switchToFirstIframeAndReadContent();
        Assert.assertTrue(framePage.defaultContentStillAccessible());
    }

    @Test(description = "Verify main frame page heading is available")
    public void framePageHeadingShouldBeVisible() {
        FramePage framePage = new FramePage(DriverFactory.getDriver()).openIframes();
        Assert.assertFalse(framePage.mainHeadingText().isBlank());
    }
}
