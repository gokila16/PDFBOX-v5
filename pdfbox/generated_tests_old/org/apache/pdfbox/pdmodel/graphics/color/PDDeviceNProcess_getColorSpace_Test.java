package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDDeviceNProcess_getColorSpace_Test {

    private PDDeviceNProcess pdDeviceNProcess;
    private COSDictionary mockDictionary;

    @BeforeEach
    void setUp() {
        mockDictionary = mock(COSDictionary.class);
        pdDeviceNProcess = new PDDeviceNProcess(mockDictionary);
    }

    @Test
    void testGetColorSpace_ReturnsColorSpace_WhenColorSpaceExists() throws IOException {
        // Arrange
        COSName mockColorSpace = COSName.getPDFName("DeviceRGB"); // Use a valid COSName
        when(mockDictionary.getDictionaryObject(COSName.COLORSPACE)).thenReturn(mockColorSpace);

        // Act
        PDColorSpace resultColorSpace = pdDeviceNProcess.getColorSpace();

        // Assert
        assertEquals(PDColorSpace.create(mockColorSpace), resultColorSpace, "The returned color space should match the expected color space.");
    }

    @Test
    void testGetColorSpace_ReturnsNull_WhenColorSpaceDoesNotExist() throws IOException {
        // Arrange
        when(mockDictionary.getDictionaryObject(COSName.COLORSPACE)).thenReturn(null);

        // Act
        PDColorSpace resultColorSpace = pdDeviceNProcess.getColorSpace();

        // Assert
        assertNull(resultColorSpace, "The returned color space should be null when no color space exists.");
    }
}