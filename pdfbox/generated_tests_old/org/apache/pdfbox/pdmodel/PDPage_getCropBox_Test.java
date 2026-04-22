package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDPage_getCropBox_Test {

    private PDPage pdPage;

    @BeforeEach
    void setUp() {
        pdPage = mock(PDPage.class);
    }

    @Test
    void testGetCropBoxReturnsCropBoxWhenPresent() {
        // Arrange
        COSArray cropBoxArray = new COSArray();
        cropBoxArray.add(new COSFloat(10)); // xMin
        cropBoxArray.add(new COSFloat(20)); // yMin
        cropBoxArray.add(new COSFloat(30)); // xMax
        cropBoxArray.add(new COSFloat(40)); // yMax

        when(pdPage.getInheritableAttribute(COSName.CROP_BOX)).thenReturn(cropBoxArray);
        when(pdPage.getMediaBox()).thenReturn(new PDRectangle(0, 0, 100, 100));

        // Act
        PDRectangle cropBox = pdPage.getCropBox();

        // Assert
        assertEquals(10, cropBox.getLowerLeftX(), "The lower left X coordinate of the crop box should be 10.");
        assertEquals(20, cropBox.getLowerLeftY(), "The lower left Y coordinate of the crop box should be 20.");
        assertEquals(30, cropBox.getUpperRightX(), "The upper right X coordinate of the crop box should be 30.");
        assertEquals(40, cropBox.getUpperRightY(), "The upper right Y coordinate of the crop box should be 40.");
    }

    @Test
    void testGetCropBoxReturnsMediaBoxWhenCropBoxNotPresent() {
        // Arrange
        PDRectangle expectedMediaBox = new PDRectangle(0, 0, 100, 100);
        when(pdPage.getInheritableAttribute(COSName.CROP_BOX)).thenReturn(null);
        when(pdPage.getMediaBox()).thenReturn(expectedMediaBox);

        // Act
        PDRectangle cropBox = pdPage.getCropBox();

        // Assert
        assertEquals(expectedMediaBox, cropBox, "When no crop box is present, the media box should be returned.");
    }
}