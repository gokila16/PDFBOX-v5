package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PDSoftMask_getBackdropColor_Test {

    private PDSoftMask pdSoftMask;
    private COSArray expectedBackdropColor;

    @BeforeEach
    public void setUp() {
        // Create a mock COSDictionary
        COSDictionary mockCOSDictionary = mock(COSDictionary.class);
        
        // Create the expected backdrop color
        expectedBackdropColor = new COSArray();
        expectedBackdropColor.add(COSName.getPDFName("1.0")); // Example color component
        expectedBackdropColor.add(COSName.getPDFName("0.0")); // Example color component
        expectedBackdropColor.add(COSName.getPDFName("0.0")); // Example color component

        // Mock the behavior of the COSDictionary to return the expected backdrop color
        when(mockCOSDictionary.getDictionaryObject(COSName.BC)).thenReturn(expectedBackdropColor);
        
        // Instantiate PDSoftMask with the mocked COSDictionary
        pdSoftMask = new PDSoftMask(mockCOSDictionary);
    }

    @Test
    public void testGetBackdropColor_WhenCalled_ReturnsBackdropColor() {
        // Act
        COSArray actualBackdropColor = pdSoftMask.getBackdropColor();

        // Assert
        assertNotNull(actualBackdropColor, "The backdrop color should not be null");
        assertEquals(expectedBackdropColor, actualBackdropColor, "The returned backdrop color should match the expected value");
    }

    @Test
    public void testGetBackdropColor_CachesBackdropColor() {
        // Act
        COSArray firstCallBackdropColor = pdSoftMask.getBackdropColor();
        COSArray secondCallBackdropColor = pdSoftMask.getBackdropColor();

        // Assert
        assertEquals(firstCallBackdropColor, secondCallBackdropColor, "Subsequent calls should return the cached backdrop color");
    }
}