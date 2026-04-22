package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class PDAppearanceContentStream_setLineWidthOnDemand_Test {

    private PDAppearanceContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock of PDAppearanceStream
        // Assuming PDAppearanceStream is an interface or a class that can be mocked
        Object appearanceStream = Mockito.mock(Object.class); // Use Object if PDAppearanceStream is not available
        // Initialize the contentStream with the mock appearanceStream
        contentStream = Mockito.spy(new PDAppearanceContentStream((PDAppearanceStream) appearanceStream));
    }

    @Test
    void testSetLineWidthOnDemand_WithLineWidthGreaterThanOne() throws IOException {
        float lineWidth = 2.0f;

        contentStream.setLineWidthOnDemand(lineWidth);

        // Verify that setLineWidth was called with the correct line width
        verify(contentStream, times(1)).setLineWidth(lineWidth);
    }

    @Test
    void testSetLineWidthOnDemand_WithLineWidthLessThanOne() throws IOException {
        float lineWidth = 0.5f;

        contentStream.setLineWidthOnDemand(lineWidth);

        // Verify that setLineWidth was called with the correct line width
        verify(contentStream, times(1)).setLineWidth(lineWidth);
    }

    @Test
    void testSetLineWidthOnDemand_WithLineWidthEqualToOne() throws IOException {
        float lineWidth = 1.0f;

        contentStream.setLineWidthOnDemand(lineWidth);

        // Verify that setLineWidth was NOT called since line width is default
        verify(contentStream, times(0)).setLineWidth(lineWidth);
    }
}