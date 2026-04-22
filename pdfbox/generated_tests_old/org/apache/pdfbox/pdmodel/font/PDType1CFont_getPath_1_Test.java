package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.geom.GeneralPath;
import java.awt.geom.Rectangle2D;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDType1CFont_getPath_1_Test {

    @Test
    public void testGetPath_ReturnsHyphenPath_WhenCodeIsHyphen() throws IOException {
        // Arrange
        PDType1CFont fontMock = Mockito.mock(PDType1CFont.class);
        Encoding encodingMock = Mockito.mock(Encoding.class);
        Mockito.when(fontMock.getEncoding()).thenReturn(encodingMock);
        Mockito.when(encodingMock.getName(0)).thenReturn("sfthyphen");
        
        GeneralPath hyphenPath = new GeneralPath();
        hyphenPath.moveTo(-1, 0);
        hyphenPath.lineTo(1, 0);
        Mockito.when(fontMock.getPath("sfthyphen")).thenReturn(hyphenPath);

        // Act
        GeneralPath resultPath = fontMock.getPath(0);

        // Assert
        assertNotNull(resultPath, "The path should not be null for hyphen code.");
        assertEquals(hyphenPath.getBounds2D(), resultPath.getBounds2D(), "The returned path should match the expected hyphen path.");
    }

    @Test
    public void testGetPath_ReturnsSpacePath_WhenCodeIsNbSpace() throws IOException {
        // Arrange
        PDType1CFont fontMock = Mockito.mock(PDType1CFont.class);
        Encoding encodingMock = Mockito.mock(Encoding.class);
        Mockito.when(fontMock.getEncoding()).thenReturn(encodingMock);
        Mockito.when(encodingMock.getName(1)).thenReturn("nbspace");
        
        GeneralPath spacePath = new GeneralPath();
        Mockito.when(fontMock.hasGlyph("space")).thenReturn(true);
        Mockito.when(fontMock.getPath("space")).thenReturn(spacePath);

        // Act
        GeneralPath resultPath = fontMock.getPath(1);

        // Assert
        assertNotNull(resultPath, "The path should not be null for non-breaking space code.");
        assertEquals(spacePath.getBounds2D(), resultPath.getBounds2D(), "The returned path should match the expected space path.");
    }

    @Test
    public void testGetPath_ReturnsEmptyPath_WhenCodeIsNbSpaceAndNoSpaceGlyph() throws IOException {
        // Arrange
        PDType1CFont fontMock = Mockito.mock(PDType1CFont.class);
        Encoding encodingMock = Mockito.mock(Encoding.class);
        Mockito.when(fontMock.getEncoding()).thenReturn(encodingMock);
        Mockito.when(encodingMock.getName(1)).thenReturn("nbspace");
        Mockito.when(fontMock.hasGlyph("space")).thenReturn(false);
        
        GeneralPath emptyPath = new GeneralPath(); // Empty path

        // Act
        GeneralPath resultPath = fontMock.getPath(1);

        // Assert
        assertNotNull(resultPath, "The path should not be null when no space glyph is present.");
        assertEquals(emptyPath.getBounds2D(), resultPath.getBounds2D(), "The returned path should be empty when no space glyph is present.");
    }

    @Test
    public void testGetPath_ReturnsCorrectPath_WhenCodeIsValid() throws IOException {
        // Arrange
        PDType1CFont fontMock = Mockito.mock(PDType1CFont.class);
        Encoding encodingMock = Mockito.mock(Encoding.class);
        Mockito.when(fontMock.getEncoding()).thenReturn(encodingMock);
        
        String expectedGlyphName = "someGlyph";
        Mockito.when(encodingMock.getName(2)).thenReturn(expectedGlyphName);
        
        GeneralPath validGlyphPath = new GeneralPath();
        validGlyphPath.append(new Rectangle2D.Double(0, 0, 1, 1), false);
        Mockito.when(fontMock.getPath(expectedGlyphName)).thenReturn(validGlyphPath);

        // Act
        GeneralPath resultPath = fontMock.getPath(2);

        // Assert
        assertNotNull(resultPath, "The path should not be null for valid glyph code.");
        assertEquals(validGlyphPath.getBounds2D(), resultPath.getBounds2D(), "The returned path should match the expected path for the valid glyph.");
    }
}