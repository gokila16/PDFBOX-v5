package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Calendar;
// import org.apache.pdfbox.cos.COSDictionary; // Already in package, no explicit import needed
// import org.apache.pdfbox.cos.COSName; // Already in package, no explicit import needed

public class COSDictionary_getDate_1_Test {

    @Test
    void returnsCalendarWhenInternalGetDateReturnsCalendar() throws Exception {
        // Scenario: Verifies that the Calendar object returned by the internal `getDate(COSName key)` method is returned when it is not null, ignoring the `defaultValue`.
        // Covers branches: Branch 1 (if block skipped)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        Calendar expectedCalendar = Calendar.getInstance();
        expectedCalendar.set(2024, Calendar.FEBRUARY, 29, 10, 30, 0);
        expectedCalendar.set(Calendar.MILLISECOND, 0); // Normalize for comparison
        
        // Use a pre-defined COSName constant as COSName.get is a hallucinated method.
        COSName key = COSName.A; // Using a public static final field from COSName
        dictionary.setDate(key, expectedCalendar); // Configure dictionary to return expectedCalendar

        Calendar defaultValue = Calendar.getInstance(); // This value should be ignored
        defaultValue.set(2000, Calendar.JANUARY, 1, 0, 0, 0); // Set to a distinct value
        defaultValue.set(Calendar.MILLISECOND, 0); // Normalize for comparison

        // Method calls:
        Calendar result = dictionary.getDate(key, defaultValue);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(defaultValue, result);
        Assertions.assertEquals(expectedCalendar.getTime(), result.getTime());
    }

    @Test
    void returnsDefaultValueWhenInternalGetDateReturnsNullAndDefaultIsNonNull() throws Exception {
        // Scenario: Verifies that the provided `defaultValue` is returned when the internal `getDate(COSName key)` method returns null and `defaultValue` is not null.
        // Covers branches: Branch 1 (retval = defaultValue)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Use a pre-defined COSName constant. By not setting a value for this key,
        // dictionary.getDate(key) will return null.
        COSName key = COSName.B; // Using a public static final field from COSName
        
        Calendar defaultValue = Calendar.getInstance();
        defaultValue.set(2023, Calendar.DECEMBER, 25); // Set to a distinct value
        defaultValue.set(Calendar.MILLISECOND, 0); // Normalize for comparison

        // Method calls:
        Calendar result = dictionary.getDate(key, defaultValue);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(defaultValue, result);
    }

    @Test
    void returnsNullWhenInternalGetDateReturnsNullAndDefaultIsNull() throws Exception {
        // Scenario: Verifies that null is returned when the internal `getDate(COSName key)` method returns null and the provided `defaultValue` is also null.
        // Covers branches: Branch 1 (retval = defaultValue)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Use a pre-defined COSName constant. By not setting a value for this key,
        // dictionary.getDate(key) will return null.
        COSName key = COSName.C; // Using a public static final field from COSName
        
        Calendar defaultValue = (Calendar) null;

        // Method calls:
        Calendar result = dictionary.getDate(key, defaultValue);

        // Assertions:
        Assertions.assertNull(result);
    }
}