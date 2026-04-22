package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPage_setBleedBox_Test {

    private PDPage testPage;

    @BeforeEach
    void setUp() {
        testPage = new PDPage();
    }

    @Test
    void testSetBleedBoxWithValidRectangle() {
        // Arrange
        PDRectangle bleedBox = new PDRectangle(10, 10, 100, 100);

        // Act
        testPage.setBleedBox(bleedBox);

        // Assert
        COSArray bleedBoxArray = (COSArray) testPage.getCOSObject().getDictionaryObject(COSName.BLEED_BOX);
        assertEquals(4, bleedBoxArray.size());
        assertEquals(bleedBox.getLowerLeftX(), ((COSFloat) bleedBoxArray.get(0)).floatValue(), 0.001);
        assertEquals(bleedBox.getLowerLeftY(), ((COSFloat) bleedBoxArray.get(1)).floatValue(), 0.001);
        assertEquals(bleedBox.getUpperRightX(), ((COSFloat) bleedBoxArray.get(2)).floatValue(), 0.001);
        assertEquals(bleedBox.getUpperRightY(), ((COSFloat) bleedBoxArray.get(3)).floatValue(), 0.001);
    }

    @Test
    void testSetBleedBoxWithNull() {
        // Act
        testPage.setBleedBox(null);

        // Assert
        assertNull(testPage.getCOSObject().getDictionaryObject(COSName.BLEED_BOX));
    }
}