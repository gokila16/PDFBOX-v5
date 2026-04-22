package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDAppearanceContentStream_setBorderLine_Test {

    private PDAppearanceContentStream appearanceContentStream;
    private PDBorderStyleDictionary borderStyleDictionary; // Use actual class
    private COSArray borderArray; // Use actual class

    @BeforeEach
    void setUp() {
        appearanceContentStream = mock(PDAppearanceContentStream.class);
        borderStyleDictionary = mock(PDBorderStyleDictionary.class); // Mock the PDBorderStyleDictionary
        borderArray = mock(COSArray.class); // Mock the COSArray
    }

    @Test
    void testSetBorderLineWithValidParameters() throws IOException {
        // Arrange
        float expectedLineWidth = 2.0f;

        // Act
        appearanceContentStream.setBorderLine(expectedLineWidth, borderStyleDictionary, borderArray);

        // Assert
        verify(appearanceContentStream).setLineWidthOnDemand(expectedLineWidth);
    }

    @Test
    void testSetBorderLineWithNullBorderStyle() throws IOException {
        // Arrange
        float expectedLineWidth = 1.5f;

        // Act
        appearanceContentStream.setBorderLine(expectedLineWidth, null, borderArray);

        // Assert
        verify(appearanceContentStream).setLineWidthOnDemand(expectedLineWidth);
    }

    @Test
    void testSetBorderLineWithNullBorderArray() throws IOException {
        // Arrange
        float expectedLineWidth = 1.0f;

        // Act
        appearanceContentStream.setBorderLine(expectedLineWidth, borderStyleDictionary, null);

        // Assert
        verify(appearanceContentStream).setLineWidthOnDemand(expectedLineWidth);
    }
}