package org.apache.pdfbox.util;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class DateConverter_toCalendar_1_Test {

    // Assuming DateConverter class exists in org.apache.pdfbox.util with the following method:
    // public static Calendar toCalendar(String text) { ... }

    @Test
    void toCalendarNullInput() throws Exception {
        // Scenario: Verifies that passing a null string returns null.
        // Covers branches: Branch 1 (true)
        // Setup: none
        // Method calls:
        Calendar result = DateConverter.toCalendar((String) null);
        // Assertions:
        assertNull(result);
    }

    @Test
    void toCalendarEmptyString() throws Exception {
        // Scenario: Verifies that passing an empty string returns null.
        // Covers branches: Branch 1 (true)
        // Setup:
        String text = "";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNull(result);
    }

    @Test
    void toCalendarWhitespaceOnlyString() throws Exception {
        // Scenario: Verifies that passing a string containing only whitespace returns null.
        // Covers branches: Branch 1 (true)
        // Setup:
        String text = "   ";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNull(result);
    }

    @Test
    void toCalendarValidDateWithDPrefix() throws Exception {
        // Scenario: Verifies that a valid date string with "D:" prefix is parsed correctly into a Calendar object.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        // Setup:
        String text = "D:20231026103000Z";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss'Z'", Locale.US);
        sdf.setTimeZone(new SimpleTimeZone(0, "UTC"));
        Date expectedDate = sdf.parse("20231026103000Z", new ParsePosition(0));
        Calendar expectedCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
        expectedCalendar.setTime(expectedDate);
        expectedCalendar.set(Calendar.DST_OFFSET, 0); // As per Javadoc
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNotNull(result);
        assertEquals(expectedCalendar.get(Calendar.YEAR), result.get(Calendar.YEAR));
        assertEquals(expectedCalendar.get(Calendar.MONTH), result.get(Calendar.MONTH));
        assertEquals(expectedCalendar.get(Calendar.DAY_OF_MONTH), result.get(Calendar.DAY_OF_MONTH));
        assertEquals(expectedCalendar.get(Calendar.HOUR_OF_DAY), result.get(Calendar.HOUR_OF_DAY));
        assertEquals(expectedCalendar.get(Calendar.MINUTE), result.get(Calendar.MINUTE));
        assertEquals(expectedCalendar.get(Calendar.SECOND), result.get(Calendar.SECOND));
        assertEquals(0, result.get(Calendar.DST_OFFSET)); // Verify DST_OFFSET is 0
    }

    @Test
    void toCalendarValidDateWithoutDPrefix() throws Exception {
        // Scenario: Verifies that a valid date string without "D:" prefix is parsed correctly into a Calendar object.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        // Setup:
        String text = "20231026103000Z";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss'Z'", Locale.US);
        sdf.setTimeZone(new SimpleTimeZone(0, "UTC"));
        Date expectedDate = sdf.parse("20231026103000Z", new ParsePosition(0));
        Calendar expectedCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
        expectedCalendar.setTime(expectedDate);
        expectedCalendar.set(Calendar.DST_OFFSET, 0); // As per Javadoc
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNotNull(result);
        assertEquals(expectedCalendar.get(Calendar.YEAR), result.get(Calendar.YEAR));
        assertEquals(expectedCalendar.get(Calendar.MONTH), result.get(Calendar.MONTH));
        assertEquals(expectedCalendar.get(Calendar.DAY_OF_MONTH), result.get(Calendar.DAY_OF_MONTH));
        assertEquals(expectedCalendar.get(Calendar.HOUR_OF_DAY), result.get(Calendar.HOUR_OF_DAY));
        assertEquals(expectedCalendar.get(Calendar.MINUTE), result.get(Calendar.MINUTE));
        assertEquals(expectedCalendar.get(Calendar.SECOND), result.get(Calendar.SECOND));
        assertEquals(0, result.get(Calendar.DST_OFFSET)); // Verify DST_OFFSET is 0
    }

    @Test
    void toCalendarInvalidDateString() throws Exception {
        // Scenario: Verifies that an unparseable date string returns null.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        String text = "D:INVALID_DATE_FORMAT";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNull(result);
    }

    @Test
    void toCalendarValidDateWithTrailingJunk() throws Exception {
        // Scenario: Verifies that a date string with valid prefix but unparsed trailing characters returns null.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        String text = "D:20231026103000Z_JUNK";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNull(result);
    }

    @Test
    void toCalendarValidDateWithLeadingSpaces() throws Exception {
        // Scenario: Verifies that a valid date string with leading spaces is parsed correctly.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        // Setup:
        String text = "   D:20231026103000Z";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss'Z'", Locale.US);
        sdf.setTimeZone(new SimpleTimeZone(0, "UTC"));
        Date expectedDate = sdf.parse("20231026103000Z", new ParsePosition(0));
        Calendar expectedCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
        expectedCalendar.setTime(expectedDate);
        expectedCalendar.set(Calendar.DST_OFFSET, 0); // As per Javadoc
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNotNull(result);
        assertEquals(expectedCalendar.get(Calendar.YEAR), result.get(Calendar.YEAR));
        assertEquals(expectedCalendar.get(Calendar.MONTH), result.get(Calendar.MONTH));
        assertEquals(expectedCalendar.get(Calendar.DAY_OF_MONTH), result.get(Calendar.DAY_OF_MONTH));
        assertEquals(expectedCalendar.get(Calendar.HOUR_OF_DAY), result.get(Calendar.HOUR_OF_DAY));
        assertEquals(expectedCalendar.get(Calendar.MINUTE), result.get(Calendar.MINUTE));
        assertEquals(expectedCalendar.get(Calendar.SECOND), result.get(Calendar.SECOND));
        assertEquals(0, result.get(Calendar.DST_OFFSET)); // Verify DST_OFFSET is 0
    }

    @Test
    void toCalendarValidDateWithTrailingSpaces() throws Exception {
        // Scenario: Verifies that a date string with valid prefix but trailing spaces returns null because the entire string is not consumed.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        String text = "D:20231026103000Z   ";
        // Method calls:
        Calendar result = DateConverter.toCalendar(text);
        // Assertions:
        assertNull(result);
    }
}