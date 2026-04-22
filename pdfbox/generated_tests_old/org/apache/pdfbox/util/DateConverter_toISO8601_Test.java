package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateConverter_toISO8601_Test {

    @Test
    public void testToISO8601_withStandardTime() {
        // Arrange
        Calendar calendar = new GregorianCalendar(2023, Calendar.OCTOBER, 5, 14, 30, 45);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));

        // Act
        String iso8601String = DateConverter.toISO8601(calendar);

        // Assert
        assertEquals("2023-10-05T14:30:45+00:00", iso8601String);
    }

    @Test
    public void testToISO8601_withDaylightSavingTime() {
        // Arrange
        Calendar calendar = new GregorianCalendar(2023, Calendar.MARCH, 15, 10, 15, 30);
        calendar.setTimeZone(TimeZone.getTimeZone("America/New_York")); // DST is in effect

        // Act
        String iso8601String = DateConverter.toISO8601(calendar);

        // Assert
        assertEquals("2023-03-15T10:15:30-04:00", iso8601String);
    }

    @Test
    public void testToISO8601_withNegativeTimezoneOffset() {
        // Arrange
        Calendar calendar = new GregorianCalendar(2023, Calendar.JULY, 20, 18, 45, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("GMT-5")); // Negative offset

        // Act
        String iso8601String = DateConverter.toISO8601(calendar);

        // Assert
        assertEquals("2023-07-20T18:45:00-05:00", iso8601String);
    }
}