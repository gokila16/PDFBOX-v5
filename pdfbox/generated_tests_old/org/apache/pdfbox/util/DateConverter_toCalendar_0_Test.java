package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Calendar;
import java.util.GregorianCalendar;

import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;

public class DateConverter_toCalendar_0_Test {

    @Test
    public void testToCalendar_withValidDateString() {
        // Arrange
        COSString validDateString = new COSString("2023-10-01T10:00:00Z");
        
        // Act
        Calendar resultCalendar = DateConverter.toCalendar(validDateString);
        
        // Assert
        Calendar expectedCalendar = new GregorianCalendar(2023, Calendar.OCTOBER, 1, 10, 0, 0);
        expectedCalendar.set(Calendar.MILLISECOND, 0);
        expectedCalendar.set(Calendar.DST_OFFSET, 0); // Ensure DST_OFFSET is 0 as per the method documentation
        
        assertEquals(expectedCalendar.getTimeInMillis(), resultCalendar.getTimeInMillis(), "The calendar should represent the same date and time.");
    }

    @Test
    public void testToCalendar_withNullInput() {
        // Arrange
        COSString nullDateString = null;
        
        // Act
        Calendar resultCalendar = DateConverter.toCalendar(nullDateString);
        
        // Assert
        assertNull(resultCalendar, "The result should be null when the input is null.");
    }

    @Test
    public void testToCalendar_withInvalidDateString() {
        // Arrange
        COSString invalidDateString = new COSString("invalid-date");
        
        // Act
        Calendar resultCalendar = DateConverter.toCalendar(invalidDateString);
        
        // Assert
        assertNull(resultCalendar, "The result should be null when the input cannot be parsed.");
    }
}