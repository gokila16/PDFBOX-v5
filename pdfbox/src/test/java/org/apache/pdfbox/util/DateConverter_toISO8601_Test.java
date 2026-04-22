package org.apache.pdfbox.util;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DateConverter_toISO8601_Test {

    @Test
    public void testWithNullCalendarThrowsNPE() throws Exception {
        // Setup: Calendar cal = null;
        Calendar cal = null;
        // Method calls: DateConverter.toISO8601(cal)
        // Assertions: assertThrows(NullPointerException.class, () -> DateConverter.toISO8601(cal));
        assertThrows(NullPointerException.class, () -> DateConverter.toISO8601(cal));
    }

    @Test
    public void testWithSpecificDateTimeAndPositiveOffset() throws Exception {
        // Setup:
        //   Calendar cal = Calendar.getInstance();
        //   cal.set(Calendar.YEAR, 2023);
        //   cal.set(Calendar.MONTH, Calendar.OCTOBER);
        //   cal.set(Calendar.DAY_OF_MONTH, 26);
        //   cal.set(Calendar.HOUR_OF_DAY, 10);
        //   cal.set(Calendar.MINUTE, 30);
        //   cal.set(Calendar.SECOND, 45);
        //   cal.set(Calendar.MILLISECOND, 0);
        //   cal.setTimeZone(TimeZone.getTimeZone("GMT+02:00"));
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2023);
        cal.set(Calendar.MONTH, Calendar.OCTOBER);
        cal.set(Calendar.DAY_OF_MONTH, 26);
        cal.set(Calendar.HOUR_OF_DAY, 10);
        cal.set(Calendar.MINUTE, 30);
        cal.set(Calendar.SECOND, 45);
        cal.set(Calendar.MILLISECOND, 0);
        cal.setTimeZone(TimeZone.getTimeZone("GMT+02:00"));
        // Method calls: String result = DateConverter.toISO8601(cal);
        String result = DateConverter.toISO8601(cal);
        // Assertions: assertEquals("2023-10-26T10:30:45+02:00", result);
        assertEquals("2023-10-26T10:30:45+02:00", result);
    }

    @Test
    public void testWithSpecificDateTimeAndNegativeOffset() throws Exception {
        // Setup:
        //   Calendar cal = Calendar.getInstance();
        //   cal.set(Calendar.YEAR, 2023);
        //   cal.set(Calendar.MONTH, Calendar.OCTOBER);
        //   cal.set(Calendar.DAY_OF_MONTH, 26);
        //   cal.set(Calendar.HOUR_OF_DAY, 10);
        //   cal.set(Calendar.MINUTE, 30);
        //   cal.set(Calendar.SECOND, 45);
        //   cal.set(Calendar.MILLISECOND, 0);
        //   cal.setTimeZone(TimeZone.getTimeZone("GMT-05:00"));
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2023);
        cal.set(Calendar.MONTH, Calendar.OCTOBER);
        cal.set(Calendar.DAY_OF_MONTH, 26);
        cal.set(Calendar.HOUR_OF_DAY, 10);
        cal.set(Calendar.MINUTE, 30);
        cal.set(Calendar.SECOND, 45);
        cal.set(Calendar.MILLISECOND, 0);
        cal.setTimeZone(TimeZone.getTimeZone("GMT-05:00"));
        // Method calls: String result = DateConverter.toISO8601(cal);
        String result = DateConverter.toISO8601(cal);
        // Assertions: assertEquals("2023-10-26T10:30:45-05:00", result);
        assertEquals("2023-10-26T10:30:45-05:00", result);
    }

    @Test
    public void testWithDateTimeDuringDST() throws Exception {
        // Scenario: Verifies conversion of a date and time during Daylight Saving Time, ensuring the DST offset is correctly included.
        // Covers branches: Branch 1 (not null path)
        // Setup:
        //   Calendar cal = Calendar.getInstance();
        //   cal.set(Calendar.YEAR, 2023);
        //   cal.set(Calendar.MONTH, Calendar.JULY); // A month typically within DST for many timezones
        //   cal.set(Calendar.DAY_OF_MONTH, 15);
        //   cal.set(Calendar.HOUR_OF_DAY, 14);
        //   cal.set(Calendar.MINUTE, 0);
        //   cal.set(Calendar.SECOND, 0);
        //   cal.set(Calendar.MILLISECOND, 0);
        //   cal.setTimeZone(TimeZone.getTimeZone("America/New_York")); // A timezone with DST
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2023);
        cal.set(Calendar.MONTH, Calendar.JULY); // A month typically within DST for many timezones
        cal.set(Calendar.DAY_OF_MONTH, 15);
        cal.set(Calendar.HOUR_OF_DAY, 14);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.setTimeZone(TimeZone.getTimeZone("America/New_York")); // A timezone with DST
        // Method calls: String result = DateConverter.toISO8601(cal);
        String result = DateConverter.toISO8601(cal);
        // Assertions: assertEquals("2023-07-15T14:00:00-04:00", result);
        assertEquals("2023-07-15T14:00:00-04:00", result);
    }

    @Test
    public void testWithDateTimeAtYearBoundary() throws Exception {
        // Scenario: Verifies conversion of a date and time at a year boundary to ISO 8601 format.
        // Covers branches: Branch 1 (not null path)
        // Setup:
        //   Calendar cal = Calendar.getInstance();
        //   cal.set(Calendar.YEAR, 2023);
        //   cal.set(Calendar.MONTH, Calendar.DECEMBER);
        //   cal.set(Calendar.DAY_OF_MONTH, 31);
        //   cal.set(Calendar.HOUR_OF_DAY, 23);
        //   cal.set(Calendar.MINUTE, 59);
        //   cal.set(Calendar.SECOND, 59);
        //   cal.set(Calendar.MILLISECOND, 0);
        //   cal.setTimeZone(TimeZone.getTimeZone("GMT+01:00"));
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2023);
        cal.set(Calendar.MONTH, Calendar.DECEMBER);
        cal.set(Calendar.DAY_OF_MONTH, 31);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 0);
        cal.setTimeZone(TimeZone.getTimeZone("GMT+01:00"));
        // Method calls: String result = DateConverter.toISO8601(cal);
        String result = DateConverter.toISO8601(cal);
        // Assertions: assertEquals("2023-12-31T23:59:59+01:00", result);
        assertEquals("2023-12-31T23:59:59+01:00", result);
    }
}