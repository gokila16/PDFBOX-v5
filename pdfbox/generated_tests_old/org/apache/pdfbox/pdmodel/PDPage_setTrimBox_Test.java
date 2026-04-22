package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDPage_setTrimBox_Test {

    private PDPage testPage;

    @BeforeEach
    public void setUp() {
        // Create a new PDDocument and PDPage for testing
        PDDocument document = new PDDocument();
        testPage = new PDPage();
        document.addPage(testPage);
    }

    @Test
    public void testSetTrimBox_WithValidRectangle_ShouldSetTrimBox() {
        // Arrange
        PDRectangle validTrimBox = new PDRectangle(10, 10, 100, 100);

        // Act
        testPage.setTrimBox(validTrimBox);

        // Assert
        COSArray trimBoxArray = (COSArray) testPage.getCOSObject().getDictionaryObject(COSName.TRIM_BOX);
        assertEquals(4, trimBoxArray.size());
        assertEquals(10.0f, ((COSFloat) trimBoxArray.get(0)).floatValue());
        assertEquals(10.0f, ((COSFloat) trimBoxArray.get(1)).floatValue());
        assertEquals(110.0f, ((COSFloat) trimBoxArray.get(2)).floatValue());
        assertEquals(110.0f, ((COSFloat) trimBoxArray.get(3)).floatValue());
    }

    @Test
    public void testSetTrimBox_WithNull_ShouldRemoveTrimBox() {
        // Arrange
        PDRectangle initialTrimBox = new PDRectangle(10, 10, 100, 100);
        testPage.setTrimBox(initialTrimBox); // Set an initial trim box

        // Act
        testPage.setTrimBox(null);

        // Assert
        assertNull(testPage.getCOSObject().getDictionaryObject(COSName.TRIM_BOX));
    }
}