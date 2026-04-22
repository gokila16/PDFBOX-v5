package org.apache.pdfbox.cos;

import java.util.Calendar;
import java.util.GregorianCalendar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSInteger; // Added import for COSInteger

public class COSDictionary_getDate_0_Test {

    @Test
    public void getDateReturnsCalendarForValidDateString() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("CreationDate"); // Replaced COSName.get
        COSString dateString = new COSString("D:20230101000000Z");
        Calendar expectedCalendar = new GregorianCalendar(2023, Calendar.JANUARY, 1, 0, 0, 0);
        expectedCalendar.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        dictionary.setItem(key, dateString);

        // Method calls:
        Calendar result = dictionary.getDate(key);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedCalendar.get(Calendar.YEAR), result.get(Calendar.YEAR));
        Assertions.assertEquals(expectedCalendar.get(Calendar.MONTH), result.get(Calendar.MONTH));
        Assertions.assertEquals(expectedCalendar.get(Calendar.DAY_OF_MONTH), result.get(Calendar.DAY_OF_MONTH));
        Assertions.assertEquals(expectedCalendar.get(Calendar.HOUR_OF_DAY), result.get(Calendar.HOUR_OF_DAY));
        Assertions.assertEquals(expectedCalendar.get(Calendar.MINUTE), result.get(Calendar.MINUTE));
        Assertions.assertEquals(expectedCalendar.get(Calendar.SECOND), result.get(Calendar.SECOND));
    }

    @Test
    public void getDateReturnsNullForInvalidDateString() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("CreationDate"); // Replaced COSName.get
        COSString invalidDateString = new COSString("NotADate");
        dictionary.setItem(key, invalidDateString);

        // Method calls:
        Calendar result = dictionary.getDate(key);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getDateReturnsNullWhenKeyDoesNotExist() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("NonExistentKey"); // Replaced COSName.get

        // Method calls:
        Calendar result = dictionary.getDate(key);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getDateReturnsNullWhenValueIsNotCOSString() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("SomeKey"); // Replaced COSName.get
        COSInteger integerValue = COSInteger.get(123L);
        dictionary.setItem(key, integerValue);

        // Method calls:
        Calendar result = dictionary.getDate(key);

        // Assertions:
        Assertions.assertNull(result);
    }
}