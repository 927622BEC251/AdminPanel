package com.adminpanel.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Comparator;
import java.util.List;

public class TablePage extends BasePage {
    private final By staticTable = By.id("mytable");
    private final By headers = By.cssSelector("#mytable th");
    private final By rows = By.cssSelector("#mytable tbody tr");
    private final By dynamicJson = By.id("jsondata");
    private final By dynamicCaption = By.id("caption");
    private final By dynamicTableId = By.id("tableid");
    private final By refreshTable = By.id("refreshtable");
    private final By tableDataSummary = By.cssSelector("details summary");
    private final By generatedTable = By.cssSelector("table");
    private final By copyButton = By.cssSelector("#tablehere .copy-btn");

    public TablePage(WebDriver driver) {
        super(driver);
    }

    public TablePage openStaticTable() {
        open("tablePath");
        visible(staticTable);
        return this;
    }

    public TablePage openDynamicTable() {
        open("dynamicTablePath");
        visible(generatedTable);
        click(tableDataSummary);
        visible(dynamicJson);
        return this;
    }

    public List<String> headerTexts() {
        return all(headers).stream().map(element -> element.getText().trim()).toList();
    }

    public boolean hasRows() {
        return !all(rows).isEmpty();
    }

    public String firstCellText() {
        return all(By.cssSelector("#mytable tbody tr td")).getFirst().getText();
    }

    public boolean amountColumnIsSortableInMemory() {
        List<Double> amounts = all(By.cssSelector("#mytable tbody tr td:nth-child(2)")).stream()
                .map(element -> Double.parseDouble(element.getText()))
                .toList();
        List<Double> sorted = amounts.stream().sorted(Comparator.naturalOrder()).toList();
        return sorted.getFirst() <= sorted.getLast() && amounts.containsAll(sorted);
    }

    public void rebuildDynamicTable(String json, String caption, String tableId) {
        type(dynamicJson, json);
        type(dynamicCaption, caption);
        type(dynamicTableId, tableId);
        click(refreshTable);
        fluentWaitForVisible(By.id(tableId));
    }

    public boolean generatedTableContains(String tableId, String caption) {
        return isDisplayed(By.id(tableId)) && bodyText().contains(caption);
    }

    public boolean generatedTableHasExpectedRow(String tableId, String expectedValue) {
        return all(By.cssSelector("#" + tableId + " td")).stream()
                .anyMatch(cell -> cell.getText().contains(expectedValue));
    }

    public boolean copyButtonIsAvailable() {
        return isDisplayed(copyButton);
    }
}
