package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_setEmbeddedDate_Test {

    private COSDictionary cosDictionary;
    private COSName embeddedName;
    private COSName dateKey;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
        embeddedName = COSName.getPDFName("EmbeddedDictionary");
        dateKey = COSName.getPDFName("DateKey");
    }

    @Test
    void testSetEmbeddedDate_WhenDictionaryIsNull_CreatesNewDictionary() {
        // Arrange
        Calendar dateToSet = new GregorianCalendar(2023, Calendar.OCTOBER, 1);

        // Act
        cosDictionary.setEmbeddedDate(embeddedName, dateKey, dateToSet);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedName);
        Calendar retrievedDate = embeddedDictionary.getDate(dateKey);
        assertEquals(dateToSet.getTimeInMillis(), retrievedDate.getTimeInMillis(), "The date should be set correctly in the newly created dictionary.");
    }

    @Test
    void testSetEmbeddedDate_WhenDictionaryExists_SetsDateCorrectly() {
        // Arrange
        Calendar initialDate = new GregorianCalendar(2023, Calendar.SEPTEMBER, 1);
        cosDictionary.setEmbeddedDate(embeddedName, dateKey, initialDate);
        
        Calendar newDateToSet = new GregorianCalendar(2023, Calendar.OCTOBER, 1);

        // Act
        cosDictionary.setEmbeddedDate(embeddedName, dateKey, newDateToSet);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedName);
        Calendar retrievedDate = embeddedDictionary.getDate(dateKey);
        assertEquals(newDateToSet.getTimeInMillis(), retrievedDate.getTimeInMillis(), "The date should be updated correctly in the existing dictionary.");
    }

    @Test
    void testSetEmbeddedDate_WhenDateIsNull_DoesNotSetDate() {
        // Arrange
        Calendar dateToSet = new GregorianCalendar(2023, Calendar.OCTOBER, 1);
        cosDictionary.setEmbeddedDate(embeddedName, dateKey, dateToSet);

        // Act
        cosDictionary.setEmbeddedDate(embeddedName, dateKey, null);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedName);
        Calendar retrievedDate = embeddedDictionary.getDate(dateKey);
        assertEquals(dateToSet.getTimeInMillis(), retrievedDate.getTimeInMillis(), "The date should not be removed when setting to null.");
        
        // Additional assertion to check that the retrieved date is not null
        assertNull(embeddedDictionary.getDate(dateKey), "The retrieved date should be null after setting to null.");
    }
}