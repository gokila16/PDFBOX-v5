package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCircle;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCircleAppearanceHandler;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDCircleAppearanceHandler_generateNormalAppearance_Test {

    private PDCircleAppearanceHandler circleAppearanceHandler;
    private PDAnnotationCircle mockAnnotation;
    private PDAppearanceContentStream mockContentStream;

    @BeforeEach
    void setUp() throws IOException {
        mockAnnotation = mock(PDAnnotationCircle.class);
        mockContentStream = mock(PDAppearanceContentStream.class);
        circleAppearanceHandler = Mockito.spy(new PDCircleAppearanceHandler(mockAnnotation));

        // Mocking the behavior of the methods used in generateNormalAppearance
        when(circleAppearanceHandler.getLineWidth()).thenReturn(2.0f);
        when(mockAnnotation.getInteriorColor()).thenReturn(null); // Simplified to avoid PDColor
        when(mockAnnotation.getConstantOpacity()).thenReturn(1.0f);
        when(mockAnnotation.getBorderEffect()).thenReturn(null);
        when(circleAppearanceHandler.getNormalAppearanceAsContentStream()).thenReturn(mockContentStream);
        when(mockAnnotation.getRectDifference()).thenReturn(new PDRectangle(0, 0, 100, 100));
        when(mockAnnotation.getRectangle()).thenReturn(new PDRectangle(0, 0, 100, 100));
    }

    @Test
    void testGenerateNormalAppearance() throws IOException {
        // Call the method under test
        circleAppearanceHandler.generateNormalAppearance();

        // Verify that the content stream methods were called with expected parameters
        verify(mockContentStream).setStrokingColorOnDemand(any());
        verify(mockContentStream).setNonStrokingColorOnDemand(any());
        verify(mockContentStream).setBorderLine(2.0f, null, null);
        verify(mockContentStream).drawShape(2.0f, true, true);

        // Additional assertions can be added here to verify the state of the annotation
        verify(mockAnnotation).setRectangle(any());
        verify(mockAnnotation).setRectDifference(any());
    }
}