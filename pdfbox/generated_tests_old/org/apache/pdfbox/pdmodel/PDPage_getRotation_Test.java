package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPage_getRotation_Test {

    private PDPage page;

    @BeforeEach
    void setUp() {
        page = mock(PDPage.class);
    }

    @Test
    void testGetRotation_WithValidRotation() {
        // Arrange
        COSNumber validRotation = mock(COSNumber.class);
        when(validRotation.intValue()).thenReturn(90);
        
        // Create a mock COSDictionary to return the valid rotation
        COSDictionary dict = mock(COSDictionary.class);
        when(dict.getDictionaryObject(COSName.ROTATE)).thenReturn(validRotation);
        when(page.getCOSObject()).thenReturn(dict);

        // Act
        int rotation = page.getRotation();

        // Assert
        assertEquals(90, rotation, "The rotation should be 90 degrees for valid input.");
    }

    @Test
    void testGetRotation_WithInvalidRotation() {
        // Arrange
        COSNumber invalidRotation = mock(COSNumber.class);
        when(invalidRotation.intValue()).thenReturn(45);
        
        // Create a mock COSDictionary to return the invalid rotation
        COSDictionary dict = mock(COSDictionary.class);
        when(dict.getDictionaryObject(COSName.ROTATE)).thenReturn(invalidRotation);
        when(page.getCOSObject()).thenReturn(dict);

        // Act
        int rotation = page.getRotation();

        // Assert
        assertEquals(0, rotation, "The rotation should be 0 degrees for invalid input.");
    }

    @Test
    void testGetRotation_WithNoRotationAttribute() {
        // Arrange
        COSDictionary dict = mock(COSDictionary.class);
        when(dict.getDictionaryObject(COSName.ROTATE)).thenReturn(null);
        when(page.getCOSObject()).thenReturn(dict);

        // Act
        int rotation = page.getRotation();

        // Assert
        assertEquals(0, rotation, "The rotation should be 0 degrees when no rotation attribute is set.");
    }

    @Test
    void testGetRotation_WithNegativeRotation() {
        // Arrange
        COSNumber negativeRotation = mock(COSNumber.class);
        when(negativeRotation.intValue()).thenReturn(-90);
        
        // Create a mock COSDictionary to return the negative rotation
        COSDictionary dict = mock(COSDictionary.class);
        when(dict.getDictionaryObject(COSName.ROTATE)).thenReturn(negativeRotation);
        when(page.getCOSObject()).thenReturn(dict);

        // Act
        int rotation = page.getRotation();

        // Assert
        assertEquals(270, rotation, "The rotation should be normalized to 270 degrees for -90 input.");
    }

    @Test
    void testGetRotation_WithRotationGreaterThan360() {
        // Arrange
        COSNumber largeRotation = mock(COSNumber.class);
        when(largeRotation.intValue()).thenReturn(450);
        
        // Create a mock COSDictionary to return the large rotation
        COSDictionary dict = mock(COSDictionary.class);
        when(dict.getDictionaryObject(COSName.ROTATE)).thenReturn(largeRotation);
        when(page.getCOSObject()).thenReturn(dict);

        // Act
        int rotation = page.getRotation();

        // Assert
        assertEquals(90, rotation, "The rotation should be normalized to 90 degrees for 450 input.");
    }
}