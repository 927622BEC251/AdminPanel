package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.DynamicPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class DynamicTests extends BaseTest {
    @Test(description = "Click all dynamically appearing buttons and verify completion message")
    public void dynamicButtonSequenceShouldComplete() {
        DynamicPage dynamicPage = new DynamicPage(DriverFactory.getDriver()).openDynamicButtons();
        List<String> ids = new ArrayList<>();
        data.at("/dynamic/buttonSequence").forEach(node -> ids.add(node.asText()));
        dynamicPage.clickButtonSequence(ids);
        Assert.assertEquals(dynamicPage.dynamicButtonMessage(), data.at("/dynamic/buttonCompleteMessage").asText());
    }

    @Test(description = "Verify redirect lands on expected destination")
    public void javascriptRedirectShouldReachDestination() {
        DynamicPage dynamicPage = new DynamicPage(DriverFactory.getDriver()).openRedirects();
        Assert.assertTrue(dynamicPage.redirectLandsOnExpectedPage());
    }

    @Test(description = "Verify countdown component becomes visible without redirect")
    public void countdownComponentShouldBecomeVisible() {
        DynamicPage dynamicPage = new DynamicPage(DriverFactory.getDriver()).openRedirects();
        Assert.assertTrue(dynamicPage.countdownCanRunWithoutRedirect());
    }

    @Test(description = "Verify dynamic page instruction message is visible before interaction")
    public void dynamicInstructionMessageShouldBeVisible() {
        DynamicPage dynamicPage = new DynamicPage(DriverFactory.getDriver()).openDynamicButtons();
        Assert.assertTrue(dynamicPage.dynamicInstructionMessageIsVisible());
    }
}
