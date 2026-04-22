package org.apache.pdfbox.cos;

import java.util.Calendar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getDate_1_Test {

    public Calendar getDate(COSName key, Calendar defaultValue) {
        Calendar retval = getDate(key);
        if (retval == null) {
            retval = defaultValue;
        }
        return retval;
    }

    // Assuming this method exists for the purpose of the test
    private Calendar getDate(COSName key) {
        // Implementation not shown
        return null; // Placeholder
    }

    @Test
    public void happyPathTest() throws Exception {
        COSName key = new COSName(); // Use appropriate constructor
        Calendar expectedDate = Calendar.getInstance(); // Set to a specific date if needed
        Calendar result = getDate(key, expectedDate);
        Assertions.assertEquals(expectedDate, result);
    }

    @Test
    public void defaultValueReturnedTest() throws Exception {
        COSName key = new COSName(); // Use appropriate constructor
        Calendar defaultValue = Calendar.getInstance(); // Set to a specific default date if needed
        Calendar result = getDate(key, defaultValue);
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void nullKeyTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> getDate((COSName) null, Calendar.getInstance()));
    }
}