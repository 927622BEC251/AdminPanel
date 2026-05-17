package com.adminpanel.tests;

import com.adminpanel.data.TestDataProviders;
import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.FormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class FormTests extends BaseTest {
    @Test(dataProvider = "validFormData", dataProviderClass = TestDataProviders.class,
            description = "Submit the HTML form with external JSON data and verify confirmation output")
    public void submitValidFormShouldShowSubmittedValues(Map<String, Object> row) {
        FormPage formPage = new FormPage(DriverFactory.getDriver()).openForm();
        formPage.submitValidForm(row);
        Assert.assertTrue(formPage.submissionContains(row.get("username").toString()));
        Assert.assertTrue(formPage.submissionContains(row.get("expectedDropdown").toString()));
    }

    @Test(description = "Verify form opens with expected default comment and selections")
    public void formDefaultValuesShouldBePresent() {
        FormPage formPage = new FormPage(DriverFactory.getDriver()).openForm();
        Assert.assertEquals(formPage.defaultComment(), data.at("/form/emptyDefaultComment").asText());
        Assert.assertTrue(formPage.defaultSelectionIsPresent(
                data.at("/form/defaultCheckbox").asText(),
                data.at("/form/defaultRadio").asText(),
                data.at("/form/defaultDropdown").asText()));
    }

    @Test(description = "Verify reset restores form defaults")
    public void resetButtonShouldRestoreDefaults() {
        FormPage formPage = new FormPage(DriverFactory.getDriver()).openForm();
        Assert.assertTrue(formPage.resetRestoresDefaults(
                data.at("/form/emptyDefaultComment").asText(),
                data.at("/form/defaultDropdown").asText()));
    }

    @Test(description = "Submit empty form and verify the application still returns a submitted values page")
    public void emptyFormSubmissionShouldReachResultsPage() {
        FormPage formPage = new FormPage(DriverFactory.getDriver()).openForm();
        formPage.submitEmptyForm();
        Assert.assertTrue(formPage.submittedPageLoaded());
    }

    @Test(description = "Verify selected dropdown value is reflected after submit")
    public void dropdownSelectionShouldRoundTrip() {
        FormPage formPage = new FormPage(DriverFactory.getDriver()).openForm();
        Assert.assertTrue(formPage.dropdownRoundTrip(data.at("/form/defaultDropdown").asText()));
    }
}
