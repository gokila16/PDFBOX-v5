package org.apache.pdfbox.pdmodel.graphics.color;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDSeparation;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB; // Using a concrete subclass
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDSeparation_setAlternateColorSpace_Test {

    private PDSeparation pdSeparation;
    private COSArray array;

    @BeforeEach
    void setUp() {
        array = new COSArray();
        pdSeparation = new PDSeparation(array);
    }

    @Test
    void testSetAlternateColorSpace_WithValidColorSpace() throws IOException {
        // Arrange
        PDColorSpace validColorSpace = PDDeviceRGB.INSTANCE; // Using a concrete instance

        // Act
        pdSeparation.setAlternateColorSpace(validColorSpace);

        // Assert
        COSBase expectedCOSObject = validColorSpace.getCOSObject();
        assertEquals(expectedCOSObject, array.get(0), "The alternate color space should be set correctly."); // Assuming index 0 for ALTERNATE_CS
    }

    @Test
    void testSetAlternateColorSpace_WithNullColorSpace() throws IOException {
        // Act
        pdSeparation.setAlternateColorSpace(null);

        // Assert
        assertEquals(null, array.get(0), "The alternate color space should be null when set to null."); // Assuming index 0 for ALTERNATE_CS
    }
}