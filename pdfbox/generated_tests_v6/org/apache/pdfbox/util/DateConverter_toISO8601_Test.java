package org.apache.pdfbox.util;

import java.util.Calendar;
import java.util.Locale;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DateConverter_toISO8601_Test {

    @Test
    public void testToISO8601HappyPath() throws Exception {
        Calendar cal = Calendar.getInstance();
        cal.set(2023, Calendar.OCTOBER, 5, 15, 30, 45);
        cal.setTimeZone(TimeZone.getTimeZone("UTC")); // Set timezone to UTC
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-10-05T15:30:45+00:00", result);
    }

    @Test
    public void testToISO8601EdgeCase() throws Exception {
        Calendar cal = Calendar.getInstance();
        cal.set(2023, Calendar.MARCH, 12, 2, 0, 0); // DST change in many regions
        cal.setTimeZone(TimeZone.getTimeZone("America/New_York")); // Set timezone to Eastern Time
        String result = DateConverter.toISO8601(cal);
        Assertions.assertEquals("2023-03-12T02:00:00-05:00", result); // Adjust expected value based on your timezone
    }

    @Test
    public void testToISO8601NullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> DateConverter.toISO8601(null));
    }
}