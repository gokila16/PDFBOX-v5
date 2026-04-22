package org.apache.pdfbox.util;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class DateConverter_toCalendar_1_Test {

    @Test
    void toCalendarReturnsNullForNullText() throws Exception {
        // Setup:
        String text = null;
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarReturnsNullForEmptyText() throws Exception {
        // Setup:
        String text = "";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarReturnsNullForWhitespaceText() throws Exception {
        // Setup:
        String text = "   \t\n";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarReturnsCalendarForValidDateString() throws Exception {
        // Setup:
        String text = "D:20231026103000Z";
        Calendar expectedCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        expectedCalendar.clear();
        expectedCalendar.set(Calendar.YEAR, 2023);
        expectedCalendar.set(Calendar.MONTH, Calendar.OCTOBER);
        expectedCalendar.set(Calendar.DAY_OF_MONTH, 26);
        expectedCalendar.set(Calendar.HOUR_OF_DAY, 10);
        expectedCalendar.set(Calendar.MINUTE, 30);
        expectedCalendar.set(Calendar.SECOND, 0);
        expectedCalendar.set(Calendar.MILLISECOND, 0);
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedCalendar.getTimeInMillis(), result.getTimeInMillis());
        Assertions.assertEquals(expectedCalendar.getTimeZone().getID(), result.getTimeZone().getID());
    }

    @Test
    void toCalendarReturnsNullForInvalidDateString() throws Exception {
        // Setup:
        String text = "D:INVALIDDATE";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarReturnsNullForDateStringWithoutDColonPrefix() throws Exception {
        // Setup:
        String text = "20231026103000Z";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarReturnsNullForDateStringWithTrailingCharacters() throws Exception {
        // Setup:
        String text = "D:20231026103000ZEXTRA";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarReturnsCalendarForValidDateStringWithLeadingSpaces() throws Exception {
        // Setup:
        String text = "   D:20231026103000Z";
        Calendar expectedCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
        expectedCalendar.clear();
        expectedCalendar.set(Calendar.YEAR, 2023);
        expectedCalendar.set(Calendar.MONTH, Calendar.OCTOBER);
        expectedCalendar.set(Calendar.DAY_OF_MONTH, 26);
        expectedCalendar.set(Calendar.HOUR_OF_DAY, 10);
        expectedCalendar.set(Calendar.MINUTE, 30);
        expectedCalendar.set(Calendar.SECOND, 0);
        expectedCalendar.set(Calendar.MILLISECOND, 0);
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedCalendar.getTimeInMillis(), result.getTimeInMillis());
        Assertions.assertEquals(expectedCalendar.getTimeZone().getID(), result.getTimeZone().getID());
    }
}