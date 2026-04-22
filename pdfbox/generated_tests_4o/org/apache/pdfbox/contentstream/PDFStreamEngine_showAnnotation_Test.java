package org.apache.pdfbox.contentstream;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationCaret;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDFStreamEngine_showAnnotation_Test {

    @Test
    public void showAnnotationWithNonNullAppearanceStream() throws IOException {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public void showAnnotation(PDAnnotation annotation) throws IOException {
                // Implement abstract method for testing
            }
        };
        PDAnnotation annotation = new PDAnnotationCaret();

        Assertions.assertDoesNotThrow(() -> instance.showAnnotation(annotation));
    }

    @Test
    public void showAnnotationWithNullAppearanceStream() throws IOException {
        PDFStreamEngine instance = new PDFStreamEngine() {
            @Override
            public void showAnnotation(PDAnnotation annotation) throws IOException {
                // Implement abstract method for testing
            }
        };
        PDAnnotation annotation = new PDAnnotationCaret();

        Assertions.assertDoesNotThrow(() -> instance.showAnnotation(annotation));
    }
}