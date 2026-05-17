package com.adminpanel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Map;

@SuppressWarnings("unchecked")
public class FormPage extends BasePage {
    private final By form = By.id("HTMLFormElements");
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By comments = By.name("comments");
    private final By checkboxes = By.cssSelector("input[name='checkboxes[]']");
    private final By radioButtons = By.cssSelector("input[name='radioval']");
    private final By multiSelect = By.name("multipleselect[]");
    private final By dropdown = By.name("dropdown");
    private final By submit = By.cssSelector("input[type='submit']");
    private final By reset = By.cssSelector("input[type='reset']");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public FormPage openForm() {
        open("formPath");
        visible(form);
        return this;
    }

    public void submitValidForm(Map<String, Object> row) {
        type(username, row.get("username").toString());
        type(password, row.get("password").toString());
        type(comments, row.get("comments").toString());
        setCheckboxes((List<String>) row.get("checkboxValues"));
        chooseRadio(row.get("radioValue").toString());
        multiSelectByValues(multiSelect, (List<String>) row.get("multiSelectValues"));
        selectByValue(dropdown, row.get("dropdownValue").toString());
        click(submit);
    }

    public boolean submissionContains(String expectedValue) {
        return bodyText().contains(expectedValue);
    }

    public String defaultComment() {
        return value(comments);
    }

    public String selectedDropdownValue() {
        return new org.openqa.selenium.support.ui.Select(visible(dropdown)).getFirstSelectedOption().getAttribute("value");
    }

    public boolean defaultSelectionIsPresent(String checkboxValue, String radioValue, String dropdownValue) {
        return selectedCheckboxValue(checkboxValue) && selectedRadioValue(radioValue) && selectedDropdownValue().equals(dropdownValue);
    }

    public boolean resetRestoresDefaults(String defaultComment, String defaultDropdown) {
        type(username, "temporary-user");
        type(comments, "temporary-comment");
        selectByValue(dropdown, "dd1");
        click(reset);
        return defaultComment().equals(defaultComment) && selectedDropdownValue().equals(defaultDropdown) && value(username).isBlank();
    }

    public void submitEmptyForm() {
        type(username, "");
        type(password, "");
        type(comments, "");
        click(submit);
    }

    public boolean submittedPageLoaded() {
        return bodyText().contains("Submitted Values") || bodyText().contains("You submitted");
    }

    public boolean dropdownRoundTrip(String optionValue) {
        selectByValue(dropdown, optionValue);
        click(submit);
        return bodyText().contains(optionValue);
    }

    private void setCheckboxes(List<String> selectedValues) {
        for (var checkbox : all(checkboxes)) {
            boolean shouldBeSelected = selectedValues.contains(checkbox.getAttribute("value"));
            if (checkbox.isSelected() != shouldBeSelected) {
                clickElement(checkbox);
            }
        }
    }

    private void chooseRadio(String selectedValue) {
        for (var radio : all(radioButtons)) {
            if (radio.getAttribute("value").equals(selectedValue)) {
                clickElement(radio);
                return;
            }
        }
        throw new IllegalArgumentException("Radio option not found: " + selectedValue);
    }

    private boolean selectedCheckboxValue(String expectedValue) {
        return all(checkboxes).stream()
                .anyMatch(element -> element.getAttribute("value").equals(expectedValue) && element.isSelected());
    }

    private boolean selectedRadioValue(String expectedValue) {
        return all(radioButtons).stream()
                .anyMatch(element -> element.getAttribute("value").equals(expectedValue) && element.isSelected());
    }
}
