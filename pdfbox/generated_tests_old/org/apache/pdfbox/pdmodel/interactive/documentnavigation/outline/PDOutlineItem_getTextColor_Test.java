package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.common.PDColor;
import org.apache.pdfbox.pdmodel.common.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.PDOutlineItem;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDOutlineItem_getTextColor_Test {

    private PDOutlineItem pdOutlineItem;

    @BeforeEach
    void setUp() {
        pdOutlineItem = new PDOutlineItem();
    }

    @Test
    void testGetTextColor_DefaultColor() {
        // Act
        PDColor textColor = pdOutlineItem.getTextColor();

        // Assert
        // The default color should be black (0, 0, 0 in RGB)
        assertEquals(new PDColor(new COSArray(), PDDeviceRGB.INSTANCE), textColor);
    }

    @Test
    void testGetTextColor_AfterSettingColor() {
        // Arrange
        COSArray customColorArray = new COSArray();
        customColorArray.add(new COSFloat(1)); // Red
        customColorArray.add(new COSFloat(0)); // Green
        customColorArray.add(new COSFloat(0)); // Blue
        pdOutlineItem.getCOSObject().setItem(COSName.C, customColorArray);

        // Act
        PDColor textColor = pdOutlineItem.getTextColor();

        // Assert
        // The color should now be red (1, 0, 0 in RGB)
        assertEquals(new PDColor(customColorArray, PDDeviceRGB.INSTANCE), textColor);
    }
}