package com.adminpanel.data;

import com.adminpanel.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

public final class TestDataProviders {
    private TestDataProviders() {
    }

    @DataProvider(name = "validFormData", parallel = false)
    public static Object[][] validFormData() {
        List<Map<String, Object>> rows = JsonDataReader.readList("testdata/form-data.json");
        Object[][] data = new Object[rows.size()][1];
        for (int index = 0; index < rows.size(); index++) {
            data[index][0] = rows.get(index);
        }
        return data;
    }
}
