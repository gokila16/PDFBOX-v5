package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPage_getMediaBox_Test {

    private PDPage pdPage;
    private COSArray mockMediaBoxArray;

    @BeforeEach
    void setUp() {
        pdPage = new PDPage();
        mockMediaBoxArray = mock(COSArray.class);
    }

    @Test
    void testGetMediaBox_WhenMediaBoxIsNull_ShouldReturnDefaultMediaBox() {
        // Arrange
        when(PDPageTree.getInheritableAttribute(pdPage, COSName.MEDIA_BOX)).thenReturn(null);

        // Act
        PDRectangle result = pdPage.getMediaBox();

        // Assert
        assertEquals(PDRectangle.LETTER, result, "Expected default media box to be U.S. Letter when media box is null.");
    }

    @Test
    void testGetMediaBox_WhenMediaBoxIsSet_ShouldReturnCorrectMediaBox() {
        // Arrange
        when(PDPageTree.getInheritableAttribute(pdPage, COSName.MEDIA_BOX)).thenReturn(mockMediaBoxArray);
        when(mockMediaBoxArray.size()).thenReturn(4); // Assuming a valid media box has 4 elements
        when(mockMediaBoxArray.get(0)).thenReturn(new COSNumber(0));
        when(mockMediaBoxArray.get(1)).thenReturn(new COSNumber(0));
        when(mockMediaBoxArray.get(2)).thenReturn(new COSNumber(100));
        when(mockMediaBoxArray.get(3)).thenReturn(new COSNumber(200));

        // Act
        PDRectangle result = pdPage.getMediaBox();

        // Assert
        assertEquals(new PDRectangle(0, 0, 100, 200), result, "Expected media box to match the one created from the COSArray.");
    }
}