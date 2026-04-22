package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPage_setArtBox_Test {

    private PDPage testPage;

    @BeforeEach
    void setUp() {
        testPage = new PDPage();
    }

    @Test
    void testSetArtBox_WithValidRectangle_ShouldSetArtBox() {
        // Arrange
        PDRectangle expectedArtBox = new PDRectangle(10, 10, 100, 100);

        // Act
        testPage.setArtBox(expectedArtBox);

        // Assert
        PDRectangle actualArtBox = new PDRectangle(testPage.getCOSObject().getDictionaryObject(COSName.ART_BOX));
        assertEquals(expectedArtBox, actualArtBox, "The ArtBox should be set to the expected PDRectangle.");
    }

    @Test
    void testSetArtBox_WithNull_ShouldRemoveArtBox() {
        // Arrange
        PDRectangle initialArtBox = new PDRectangle(10, 10, 100, 100);
        testPage.setArtBox(initialArtBox); // Set initial value

        // Act
        testPage.setArtBox(null);

        // Assert
        Object actualArtBox = testPage.getCOSObject().getDictionaryObject(COSName.ART_BOX);
        assertNull(actualArtBox, "The ArtBox should be removed when set to null.");
    }
}