package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;

class PDPage_setCropBox_Test {

    private PDPage pdPage;
    private PDRectangle validCropBox;

    @BeforeEach
    void setUp() {
        pdPage = Mockito.mock(PDPage.class);
        validCropBox = new PDRectangle(100, 100, 200, 200);
    }

    @Test
    void testSetCropBoxWithValidCropBox() {
        // Arrange
        COSArray expectedCropBoxArray = validCropBox.getCOSArray();
        
        // Act
        pdPage.setCropBox(validCropBox);
        
        // Assert
        Mockito.verify(pdPage).setItem(COSName.CROP_BOX, expectedCropBoxArray);
    }

    @Test
    void testSetCropBoxWithNull() {
        // Act
        pdPage.setCropBox(null);
        
        // Assert
        Mockito.verify(pdPage).removeItem(COSName.CROP_BOX);
    }
}