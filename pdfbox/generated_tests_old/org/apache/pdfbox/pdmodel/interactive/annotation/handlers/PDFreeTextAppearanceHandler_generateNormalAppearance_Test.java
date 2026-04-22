package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFreeText;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDFreeTextAppearanceHandler;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDFreeTextAppearanceHandler_generateNormalAppearance_Test {

    private PDFreeTextAppearanceHandler appearanceHandler;
    private PDAnnotationFreeText annotation;

    @BeforeEach
    void setUp() {
        annotation = mock(PDAnnotationFreeText.class);
        appearanceHandler = new PDFreeTextAppearanceHandler(annotation);
    }

    @Test
    void testGenerateNormalAppearance_withValidCallout() throws IOException {
        // Arrange
        when(annotation.getIntent()).thenReturn(PDAnnotationFreeText.IT_FREE_TEXT_CALLOUT);
        when(annotation.getCallout()).thenReturn(new float[]{10, 10, 20, 20});
        when(annotation.getConstantOpacity()).thenReturn(1.0f);
        when(annotation.getContents()).thenReturn("Sample Text");
        when(annotation.getColor()).thenReturn(new PDColor(new float[]{1, 0, 0}, PDDeviceRGB.INSTANCE)); // Red color
        when(annotation.getBorderStyle()).thenReturn(mock(PDBorderStyleDictionary.class)); // Mocking BorderStyle
        
        // Act
        appearanceHandler.generateNormalAppearance();

        // Assert
        // Verify that the rectangle has been modified based on the callout
        PDRectangle rectangle = annotation.getRectangle();
        assertEquals(0, rectangle.getLowerLeftX(), "Lower left X should be adjusted based on callout.");
        assertEquals(0, rectangle.getLowerLeftY(), "Lower left Y should be adjusted based on callout.");
        assertEquals(30, rectangle.getUpperRightX(), "Upper right X should be adjusted based on callout.");
        assertEquals(30, rectangle.getUpperRightY(), "Upper right Y should be adjusted based on callout.");
    }

    @Test
    void testGenerateNormalAppearance_withNoCallout() throws IOException {
        // Arrange
        when(annotation.getIntent()).thenReturn("SomeOtherIntent");
        when(annotation.getCallout()).thenReturn(null);
        when(annotation.getConstantOpacity()).thenReturn(1.0f);
        when(annotation.getContents()).thenReturn("Another Sample Text");
        when(annotation.getColor()).thenReturn(new PDColor(new float[]{0, 1, 0}, PDDeviceRGB.INSTANCE)); // Green color
        
        // Act
        appearanceHandler.generateNormalAppearance();

        // Assert
        // Verify that the rectangle remains unchanged when there is no callout
        PDRectangle rectangle = annotation.getRectangle();
        assertEquals(0, rectangle.getLowerLeftX(), "Lower left X should remain unchanged.");
        assertEquals(0, rectangle.getLowerLeftY(), "Lower left Y should remain unchanged.");
        assertEquals(0, rectangle.getUpperRightX(), "Upper right X should remain unchanged.");
        assertEquals(0, rectangle.getUpperRightY(), "Upper right Y should remain unchanged.");
    }
}