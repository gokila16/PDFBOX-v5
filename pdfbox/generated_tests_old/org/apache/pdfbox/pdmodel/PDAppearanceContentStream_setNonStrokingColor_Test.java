package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.verify;

class PDAppearanceContentStream_setNonStrokingColor_Test {

    private PDAppearanceContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock PDAppearanceStream to pass to the constructor
        PDAppearanceStream appearanceStream = Mockito.mock(PDAppearanceStream.class);
        contentStream = Mockito.spy(new PDAppearanceContentStream(appearanceStream));
    }

    @Test
    void testSetNonStrokingColor_Gray() {
        float[] grayColor = {0.5f}; // Single component for gray
        try {
            contentStream.setNonStrokingColor(grayColor);
            // Verify that the correct operator for non-stroking gray is written
            verify(contentStream).writeOperator("G"); // Assuming "G" is the operator for non-stroking gray
        } catch (IOException e) {
            // Handle the exception or fail the test
            e.printStackTrace();
        }
    }

    @Test
    void testSetNonStrokingColor_RGB() {
        float[] rgbColor = {0.1f, 0.2f, 0.3f}; // Three components for RGB
        try {
            contentStream.setNonStrokingColor(rgbColor);
            // Verify that the correct operator for non-stroking RGB is written
            verify(contentStream).writeOperator("rg"); // Assuming "rg" is the operator for non-stroking RGB
        } catch (IOException e) {
            // Handle the exception or fail the test
            e.printStackTrace();
        }
    }

    @Test
    void testSetNonStrokingColor_CMYK() {
        float[] cmykColor = {0.1f, 0.2f, 0.3f, 0.4f}; // Four components for CMYK
        try {
            contentStream.setNonStrokingColor(cmykColor);
            // Verify that the correct operator for non-stroking CMYK is written
            verify(contentStream).writeOperator("k"); // Assuming "k" is the operator for non-stroking CMYK
        } catch (IOException e) {
            // Handle the exception or fail the test
            e.printStackTrace();
        }
    }

    @Test
    void testSetNonStrokingColor_InvalidComponents() {
        float[] invalidColor = {0.1f, 0.2f}; // Invalid number of components
        try {
            contentStream.setNonStrokingColor(invalidColor);
            // Verify that no operator is written for invalid component count
            Mockito.verify(contentStream, Mockito.never()).writeOperator(Mockito.any());
        } catch (IOException e) {
            // Handle the exception or fail the test
            e.printStackTrace();
        }
    }
}