package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDAnnotationInk_setInkList_Test {

    private PDAnnotationInk annotationInk;

    @BeforeEach
    void setUp() {
        annotationInk = new PDAnnotationInk();
    }

    @Test
    void testSetInkList_NullInkList_RemovesInkList() {
        // Arrange
        float[][] inkList = null;

        // Act
        annotationInk.setInkList(inkList);

        // Assert
        assertNull(annotationInk.getCOSObject().getItem(COSName.INKLIST), "InkList should be removed when null is set.");
    }

    @Test
    void testSetInkList_ValidInkList_SetsInkListCorrectly() {
        // Arrange
        float[][] inkList = {
            {10.0f, 20.0f, 30.0f, 40.0f},
            {50.0f, 60.0f, 70.0f, 80.0f}
        };

        // Act
        annotationInk.setInkList(inkList);

        // Assert
        COSArray inkListArray = (COSArray) annotationInk.getCOSObject().getItem(COSName.INKLIST);
        assertEquals(2, inkListArray.size(), "InkList should contain two paths.");

        // Verify the first path
        COSArray firstPath = (COSArray) inkListArray.get(0);
        assertEquals(4, firstPath.size(), "First path should contain four coordinates.");
        assertEquals(10.0f, ((COSNumber) firstPath.get(0)).floatValue(), "First coordinate of first path should be 10.0f.");
        assertEquals(20.0f, ((COSNumber) firstPath.get(1)).floatValue(), "Second coordinate of first path should be 20.0f.");
        assertEquals(30.0f, ((COSNumber) firstPath.get(2)).floatValue(), "Third coordinate of first path should be 30.0f.");
        assertEquals(40.0f, ((COSNumber) firstPath.get(3)).floatValue(), "Fourth coordinate of first path should be 40.0f.");

        // Verify the second path
        COSArray secondPath = (COSArray) inkListArray.get(1);
        assertEquals(4, secondPath.size(), "Second path should contain four coordinates.");
        assertEquals(50.0f, ((COSNumber) secondPath.get(0)).floatValue(), "First coordinate of second path should be 50.0f.");
        assertEquals(60.0f, ((COSNumber) secondPath.get(1)).floatValue(), "Second coordinate of second path should be 60.0f.");
        assertEquals(70.0f, ((COSNumber) secondPath.get(2)).floatValue(), "Third coordinate of second path should be 70.0f.");
        assertEquals(80.0f, ((COSNumber) secondPath.get(3)).floatValue(), "Fourth coordinate of second path should be 80.0f.");
    }
}