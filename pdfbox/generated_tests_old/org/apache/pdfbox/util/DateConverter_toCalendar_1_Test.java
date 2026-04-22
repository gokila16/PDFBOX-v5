package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DateConverter_toCalendar_1_Test {

    @Test
    public void testToCalendar_ValidDateString_ReturnsCorrectCalendar() {
        // Arrange
        String validDateString = "D:20230315120000Z"; // March 15, 2023, 12:00:00 UTC
        Calendar expectedCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        expectedCalendar.set(2023, Calendar.MARCH, 15, 12, 0, 0);
        expectedCalendar.set(Calendar.MILLISECOND, 0); // Set milliseconds to 0

        // Act
        Calendar actualCalendar = DateConverter.toCalendar(validDateString);

        // Assert
        assertEquals(expectedCalendar.getTimeInMillis(), actualCalendar.getTimeInMillis(), "The calendar should represent the correct date and time.");
    }

    @Test
    public void testToCalendar_EmptyString_ReturnsNull() {
        // Arrange
        String emptyDateString = "";

        // Act
        Calendar actualCalendar = DateConverter.toCalendar(emptyDateString);

        // Assert
        assertNull(actualCalendar, "An empty string should return null.");
    }

    @Test
    public void testToCalendar_NullString_ReturnsNull() {
        // Arrange
        String nullDateString = null;

        // Act
        Calendar actualCalendar = DateConverter.toCalendar(nullDateString);

        // Assert
        assertNull(actualCalendar, "A null string should return null.");
    }

    @Test
    public void testToCalendar_InvalidDateString_ReturnsNull() {
        // Arrange
        String invalidDateString = "D:InvalidDate";

        // Act
        Calendar actualCalendar = DateConverter.toCalendar(invalidDateString);

        // Assert
        assertNull(actualCalendar, "An invalid date string should return null.");
    }
}