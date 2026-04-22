package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.MissingResourceException;

import static org.junit.jupiter.api.Assertions.*;

class PDColorSpace_create_Test {

    @Test
    void testCreateWithCOSNameDeviceRGB() throws IOException {
        // Arrange
        COSName colorSpaceName = COSName.getPDFName("DeviceRGB");
        PDResources resources = new PDResources();
        boolean wasDefault = false;

        // Act
        PDColorSpace colorSpace = PDColorSpace.create(colorSpaceName, resources, wasDefault);

        // Assert
        assertNotNull(colorSpace, "Color space should not be null");
        assertTrue(colorSpace instanceof PDDeviceRGB, "Expected color space to be an instance of PDDeviceRGB");
    }

    @Test
    void testCreateWithCOSArray() throws IOException {
        // Arrange
        COSArray colorSpaceArray = new COSArray();
        colorSpaceArray.add(COSName.getPDFName("CalRGB"));
        PDResources resources = new PDResources();
        boolean wasDefault = false;

        // Act
        PDColorSpace colorSpace = PDColorSpace.create(colorSpaceArray, resources, wasDefault);

        // Assert
        assertNotNull(colorSpace, "Color space should not be null");
        assertTrue(colorSpace instanceof PDCalRGB, "Expected color space to be an instance of PDCalRGB");
    }

    @Test
    void testCreateWithMissingResourceException() {
        // Arrange
        COSName colorSpaceName = COSName.getPDFName("DeviceCMYK");
        PDResources resources = new PDResources(); // No color space added
        boolean wasDefault = false;

        // Act & Assert
        MissingResourceException exception = assertThrows(MissingResourceException.class, () -> {
            PDColorSpace.create(colorSpaceName, resources, wasDefault);
        });
        assertEquals("Missing color space: " + colorSpaceName.getName(), exception.getMessage());
    }

    @Test
    void testCreateWithEmptyCOSArray() {
        // Arrange
        COSArray emptyArray = new COSArray();
        PDResources resources = new PDResources();
        boolean wasDefault = false;

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDColorSpace.create(emptyArray, resources, wasDefault);
        });
        assertEquals("Colorspace array is empty", exception.getMessage());
    }

    @Test
    void testCreateWithInvalidCOSName() {
        // Arrange
        COSName invalidColorSpaceName = COSName.getPDFName("INVALID");
        PDResources resources = new PDResources();
        boolean wasDefault = false;

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDColorSpace.create(invalidColorSpaceName, resources, wasDefault);
        });
        assertEquals("Unknown color space: " + invalidColorSpaceName.getName(), exception.getMessage());
    }
}