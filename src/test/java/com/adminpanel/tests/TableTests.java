package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.pages.TablePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TableTests extends BaseTest {
    @Test(description = "Verify static table headers are present")
    public void staticTableHeadersShouldBePresent() {
        TablePage tablePage = new TablePage(DriverFactory.getDriver()).openStaticTable();
        Assert.assertTrue(tablePage.headerTexts().contains(data.at("/table/headers/0").asText()));
        Assert.assertTrue(tablePage.headerTexts().contains(data.at("/table/headers/1").asText()));
    }

    @Test(description = "Verify static table rows are displayed")
    public void staticTableRowsShouldBeDisplayed() {
        TablePage tablePage = new TablePage(DriverFactory.getDriver()).openStaticTable();
        Assert.assertTrue(tablePage.hasRows());
    }

    @Test(description = "Verify first row data is accessible")
    public void staticTableFirstCellShouldMatchExpectedData() {
        TablePage tablePage = new TablePage(DriverFactory.getDriver()).openStaticTable();
        Assert.assertTrue(tablePage.firstCellText().contains(data.at("/table/firstName").asText()));
    }

    @Test(description = "Verify amount column data can be sorted for table validation")
    public void staticTableAmountColumnShouldBeSortableForValidation() {
        TablePage tablePage = new TablePage(DriverFactory.getDriver()).openStaticTable();
        Assert.assertTrue(tablePage.amountColumnIsSortableInMemory());
    }

    @Test(description = "Verify dynamic table can be rebuilt with admin audit data")
    public void dynamicTableShouldRefreshWithCustomData() {
        TablePage tablePage = new TablePage(DriverFactory.getDriver()).openDynamicTable();
        tablePage.rebuildDynamicTable(
                data.at("/table/dynamicJson").asText(),
                data.at("/table/dynamicCaption").asText(),
                data.at("/table/dynamicTableId").asText());
        Assert.assertTrue(tablePage.generatedTableContains(
                data.at("/table/dynamicTableId").asText(),
                data.at("/table/dynamicCaption").asText()));
    }

    @Test(description = "Verify generated table contains expected row data and widget control")
    public void generatedTableShouldExposeRowDataAndCopyControl() {
        TablePage tablePage = new TablePage(DriverFactory.getDriver()).openDynamicTable();
        tablePage.rebuildDynamicTable(
                data.at("/table/dynamicJson").asText(),
                data.at("/table/dynamicCaption").asText(),
                data.at("/table/dynamicTableId").asText());
        Assert.assertTrue(tablePage.generatedTableHasExpectedRow(
                data.at("/table/dynamicTableId").asText(),
                data.at("/table/expectedDynamicName").asText()));
        Assert.assertTrue(tablePage.copyButtonIsAvailable());
    }
}
