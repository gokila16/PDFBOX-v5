package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getBoolean_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = mock(COSDictionary.class);
    }

    @Test
    void testGetBoolean_ReturnsTrue_WhenCOSBooleanIsTrue() {
        // Arrange
        COSName firstKey = COSName.getPDFName("key1");
        COSName secondKey = COSName.getPDFName("key2");
        boolean defaultValue = false;

        when(cosDictionary.getDictionaryObject(firstKey, secondKey)).thenReturn(COSBoolean.TRUE);

        // Act
        boolean result = cosDictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assert
        assertEquals(true, result, "Expected result to be true when COSBoolean is TRUE");
    }

    @Test
    void testGetBoolean_ReturnsFalse_WhenCOSBooleanIsFalse() {
        // Arrange
        COSName firstKey = COSName.getPDFName("key1");
        COSName secondKey = COSName.getPDFName("key2");
        boolean defaultValue = true;

        when(cosDictionary.getDictionaryObject(firstKey, secondKey)).thenReturn(COSBoolean.FALSE);

        // Act
        boolean result = cosDictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assert
        assertEquals(false, result, "Expected result to be false when COSBoolean is FALSE");
    }

    @Test
    void testGetBoolean_ReturnsDefaultValue_WhenCOSBooleanIsNull() {
        // Arrange
        COSName firstKey = COSName.getPDFName("key1");
        COSName secondKey = COSName.getPDFName("key2");
        boolean defaultValue = true;

        // Mock the behavior to return null
        when(cosDictionary.getDictionaryObject(firstKey, secondKey)).thenReturn(null);

        // Act
        boolean result = cosDictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected result to be default value when COSBoolean is null");
    }
}