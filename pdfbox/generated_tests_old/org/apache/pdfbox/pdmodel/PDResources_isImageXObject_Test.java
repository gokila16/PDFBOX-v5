package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDResources_isImageXObject_Test {

    private PDResources pdResources;

    @BeforeEach
    void setUp() {
        pdResources = new PDResources();
    }

    @Test
    void testIsImageXObject_WithImageXObject_ReturnsTrue() {
        // Arrange
        COSName imageXObjectName = COSName.getPDFName("Image1");
        COSStream imageStream = new COSStream();
        imageStream.setItem(COSName.SUBTYPE, COSName.IMAGE);
        
        // Assuming there is a method to add a COSStream directly
        pdResources.getCOSObject().setItem(imageXObjectName, imageStream); // Use the correct method to add the stream

        // Act
        boolean result = pdResources.isImageXObject(imageXObjectName);

        // Assert
        assertTrue(result, "Expected isImageXObject to return true for an image XObject.");
    }

    @Test
    void testIsImageXObject_WithNonImageXObject_ReturnsFalse() {
        // Arrange
        COSName nonImageXObjectName = COSName.getPDFName("NonImage1");
        COSStream nonImageStream = new COSStream();
        nonImageStream.setItem(COSName.SUBTYPE, COSName.FORM);
        
        // Assuming there is a method to add a COSStream directly
        pdResources.getCOSObject().setItem(nonImageXObjectName, nonImageStream); // Use the correct method to add the stream

        // Act
        boolean result = pdResources.isImageXObject(nonImageXObjectName);

        // Assert
        assertFalse(result, "Expected isImageXObject to return false for a non-image XObject.");
    }

    @Test
    void testIsImageXObject_WithNullXObject_ReturnsFalse() {
        // Arrange
        COSName nullXObjectName = COSName.getPDFName("NullImage");

        // Act
        boolean result = pdResources.isImageXObject(nullXObjectName);

        // Assert
        assertFalse(result, "Expected isImageXObject to return false for a non-existing XObject.");
    }
}