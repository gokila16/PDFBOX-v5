package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class COSDictionary_getDate_0_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    public void setUp() {
        cosDictionary = Mockito.mock(COSDictionary.class);
    }

    @Test
    public void testGetDate_ValidDateKey_ReturnsCorrectCalendar() {
        // Arrange
        COSName dateKey = COSName.getPDFName("CreationDate");
        COSString dateString = new COSString("D:20230101120000Z"); // Example date string
        Calendar expectedCalendar = new GregorianCalendar(2023, Calendar.JANUARY, 1, 12, 0, 0);
        expectedCalendar.set(Calendar.MILLISECOND, 0);
        
        // Mock the behavior of getDictionaryObject to return the date string
        Mockito.when(cosDictionary.getDictionaryObject(dateKey)).thenReturn(dateString);

        // Act
        Calendar actualCalendar = cosDictionary.getDate(dateKey);

        // Assert
        assertEquals(expectedCalendar.getTimeInMillis(), actualCalendar.getTimeInMillis(), 
                     "The returned calendar should match the expected calendar.");
    }

    @Test
    public void testGetDate_InvalidKey_ReturnsNull() {
        // Arrange
        COSName invalidKey = COSName.getPDFName("InvalidDateKey");
        Mockito.when(cosDictionary.getDictionaryObject(invalidKey)).thenReturn(null);

        // Act
        Calendar actualCalendar = cosDictionary.getDate(invalidKey);

        // Assert
        assertNull(actualCalendar, "The returned calendar should be null for an invalid key.");
    }

    @Test
    public void testGetDate_NonStringObject_ReturnsNull() {
        // Arrange
        COSName nonStringKey = COSName.getPDFName("NonStringKey");
        COSBase nonStringObject = Mockito.mock(COSBase.class);
        Mockito.when(cosDictionary.getDictionaryObject(nonStringKey)).thenReturn(nonStringObject);

        // Act
        Calendar actualCalendar = cosDictionary.getDate(nonStringKey);

        // Assert
        assertNull(actualCalendar, "The returned calendar should be null when the object is not a COSString.");
    }
}