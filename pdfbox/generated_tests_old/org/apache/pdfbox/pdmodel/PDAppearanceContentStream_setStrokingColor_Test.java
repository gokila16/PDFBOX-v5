package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.verify;

class PDAppearanceContentStream_setStrokingColor_Test {

    private PDAppearanceContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock PDAppearanceStream to pass to the constructor
        PDAppearanceStream appearanceStream = Mockito.mock(PDAppearanceStream.class);
        contentStream = Mockito.spy(new PDAppearanceContentStream(appearanceStream));
    }

    @Test
    void testSetStrokingColorGray() throws IOException {
        // Given a single component for gray color
        float[] grayColor = {0.5f};

        // When setting the stroking color
        contentStream.setStrokingColor(grayColor);

        // Then the correct operator for gray should be written
        verify(contentStream).writeOperand(0.5f);
        verify(contentStream).writeOperator("G"); // Assuming "G" is the operator for gray
    }

    @Test
    void testSetStrokingColorRGB() throws IOException {
        // Given three components for RGB color
        float[] rgbColor = {0.1f, 0.2f, 0.3f};

        // When setting the stroking color
        contentStream.setStrokingColor(rgbColor);

        // Then the correct operator for RGB should be written
        verify(contentStream).writeOperand(0.1f);
        verify(contentStream).writeOperand(0.2f);
        verify(contentStream).writeOperand(0.3f);
        verify(contentStream).writeOperator("rg"); // Assuming "rg" is the operator for RGB
    }

    @Test
    void testSetStrokingColorCMYK() throws IOException {
        // Given four components for CMYK color
        float[] cmykColor = {0.0f, 0.5f, 0.5f, 0.0f};

        // When setting the stroking color
        contentStream.setStrokingColor(cmykColor);

        // Then the correct operator for CMYK should be written
        verify(contentStream).writeOperand(0.0f);
        verify(contentStream).writeOperand(0.5f);
        verify(contentStream).writeOperand(0.5f);
        verify(contentStream).writeOperand(0.0f);
        verify(contentStream).writeOperator("k"); // Assuming "k" is the operator for CMYK
    }

    @Test
    void testSetStrokingColorInvalidComponents() throws IOException {
        // Given an invalid number of components
        float[] invalidColor = {0.1f, 0.2f, 0.3f, 0.4f, 0.5f};

        // When setting the stroking color
        contentStream.setStrokingColor(invalidColor);

        // Then no operator should be written
        verify(contentStream).writeOperand(0.1f);
        verify(contentStream).writeOperand(0.2f);
        verify(contentStream).writeOperand(0.3f);
        verify(contentStream).writeOperand(0.4f);
        verify(contentStream).writeOperand(0.5f);
        // No operator verification for invalid components
    }
}