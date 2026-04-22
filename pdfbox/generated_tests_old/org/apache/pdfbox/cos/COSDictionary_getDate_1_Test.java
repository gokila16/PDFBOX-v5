package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Calendar;
import java.util.GregorianCalendar;

class COSDictionary_getDate_1_Test {

    @Test
    void testGetDate_ReturnsValidDate_WhenKeyExists() {
        // Arrange
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("DateKey");
        Calendar expectedDate = new GregorianCalendar(2023, Calendar.OCTOBER, 1);
        dictionary.setDate(key, expectedDate); // Assuming setDate is a method to add a date to the dictionary

        // Act
        Calendar actualDate = dictionary.getDate(key, new GregorianCalendar(2000, Calendar.JANUARY, 1));

        // Assert
        assertEquals(expectedDate.getTimeInMillis(), actualDate.getTimeInMillis(), "The returned date should match the expected date.");
    }

    @Test
    void testGetDate_ReturnsDefaultValue_WhenKeyDoesNotExist() {
        // Arrange
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("NonExistentKey");
        Calendar defaultDate = new GregorianCalendar(2000, Calendar.JANUARY, 1);

        // Act
        Calendar actualDate = dictionary.getDate(key, defaultDate);

        // Assert
        assertEquals(defaultDate.getTimeInMillis(), actualDate.getTimeInMillis(), "The returned date should be the default value when the key does not exist.");
    }

    @Test
    void testGetDate_ReturnsDefaultValue_WhenDateIsInvalid() {
        // Arrange
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("InvalidDateKey");
        Calendar defaultDate = new GregorianCalendar(2000, Calendar.JANUARY, 1);
        dictionary.setDate(key, null); // Assuming setting a null date is considered invalid

        // Act
        Calendar actualDate = dictionary.getDate(key, defaultDate);

        // Assert
        assertEquals(defaultDate.getTimeInMillis(), actualDate.getTimeInMillis(), "The returned date should be the default value when the date is invalid.");
    }
}