package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFField_setClearFieldFlags_Test {

    private FDFField fdfField;
    private FDFField mockFDFField;

    @BeforeEach
    void setUp() {
        // Create a valid COSDictionary to instantiate FDFField
        COSDictionary cosDictionary = new COSDictionary();
        fdfField = new FDFField(cosDictionary); // Use a valid constructor

        // Create a mock of the FDFField class
        mockFDFField = mock(FDFField.class);
    }

    @Test
    void testSetClearFieldFlags_WithValidInteger() {
        // Arrange
        Integer clearFieldFlags = 5;

        // Act
        fdfField.setClearFieldFlags(clearFieldFlags);

        // Assert
        COSInteger expectedValue = COSInteger.get(clearFieldFlags);
        verify(mockFDFField).setItem(COSName.CLR_FF, expectedValue);
    }

    @Test
    void testSetClearFieldFlags_WithNull() {
        // Arrange
        Integer clearFieldFlags = null;

        // Act
        fdfField.setClearFieldFlags(clearFieldFlags);

        // Assert
        verify(mockFDFField).setItem(COSName.CLR_FF, null);
    }
}