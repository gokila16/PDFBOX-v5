package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDOutlineItem_setTextColor_Test {

    private PDOutlineItem outlineItem;

    @BeforeEach
    void setUp() {
        outlineItem = new PDOutlineItem();
    }

    @Test
    void testSetTextColor_SetsCorrectRGBValues() {
        // Arrange
        Color expectedColor = new Color(255, 100, 50); // RGB values
        COSArray expectedArray = new COSArray();
        expectedArray.add(new COSFloat(expectedColor.getRed() / 255f));
        expectedArray.add(new COSFloat(expectedColor.getGreen() / 255f));
        expectedArray.add(new COSFloat(expectedColor.getBlue() / 255f));

        // Act
        outlineItem.setTextColor(expectedColor);

        // Assert
        COSArray actualArray = (COSArray) outlineItem.getCOSObject().getItem(COSName.C);
        
        // Compare the individual elements of the COSArray
        assertEquals(expectedArray.size(), actualArray.size(), "The size of the RGB arrays should match.");
        for (int i = 0; i < expectedArray.size(); i++) {
            assertEquals(expectedArray.get(i), actualArray.get(i), "The RGB values at index " + i + " should match.");
        }
    }
}