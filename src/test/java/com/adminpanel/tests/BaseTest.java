package com.adminpanel.tests;

import com.adminpanel.driver.DriverFactory;
import com.adminpanel.utils.JsonDataReader;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    protected JsonNode data;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        data = JsonDataReader.readTree("testdata/ui-data.json");
        DriverFactory.createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
