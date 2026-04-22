package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDSoftMask_create_Test {

    @Test
    public void testCreateWithNoneCOSName() {
        // Arrange
        COSBase noneCOSName = COSName.NONE;

        // Act
        PDSoftMask result = PDSoftMask.create(noneCOSName);

        // Assert
        assertNull(result, "Expected result to be null when passing COSName.NONE");
    }

    @Test
    public void testCreateWithInvalidCOSName() {
        // Arrange
        COSBase invalidCOSName = COSName.getPDFName("InvalidName");

        // Act
        PDSoftMask result = PDSoftMask.create(invalidCOSName);

        // Assert
        assertNull(result, "Expected result to be null when passing an invalid COSName");
    }

    @Test
    public void testCreateWithValidCOSDictionary() {
        // Arrange
        COSDictionary validCOSDictionary = new COSDictionary();
        validCOSDictionary.setItem(COSName.TYPE, COSName.getPDFName("SoftMask"));

        // Act
        PDSoftMask result = PDSoftMask.create(validCOSDictionary);

        // Assert
        assertNotNull(result, "Expected result to be a valid PDSoftMask instance when passing a valid COSDictionary");
    }

    @Test
    public void testCreateWithInvalidCOSBase() {
        // Arrange
        COSBase invalidCOSBase = new COSBase() {
            // No need to implement accept method for this test
        };

        // Act
        PDSoftMask result = PDSoftMask.create(invalidCOSBase);

        // Assert
        assertNull(result, "Expected result to be null when passing an invalid COSBase");
    }
}