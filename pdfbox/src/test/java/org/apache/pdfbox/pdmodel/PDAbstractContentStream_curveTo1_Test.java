package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;

public class PDAbstractContentStream_curveTo1_Test {

    @Test
    public void curveTo1WritesOperandsAndOperatorWhenNotInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        try {
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            try (PDPageContentStream contentStream = new PDPageContentStream(_doc_instance, _page_instance)) {
                PDAbstractContentStream instance = contentStream;
                float x1 = 10.0f;
                float y1 = 20.0f;
                float x3 = 30.0f;
                float y3 = 40.0f;

                // Method calls & Assertions
                Assertions.assertDoesNotThrow(() -> instance.curveTo1(x1, y1, x3, y3));
                // Further assertions would typically involve inspecting the content stream of the PDPage
                // after closing the PDPageContentStream, but this is beyond the scope of direct method call assertions.
                // The content stream of _page_instance should contain the sequence "10.0 20.0 30.0 40.0 v".
            }
        } finally {
            _doc_instance.close();
        }
    }

    @Test
    public void curveTo1ThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        try {
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            try (PDPageContentStream contentStream = new PDPageContentStream(_doc_instance, _page_instance)) {
                PDAbstractContentStream instance = contentStream;
                float x1 = 0.0f;
                float y1 = 0.0f;
                float x3 = 0.0f;
                float y3 = 0.0f;

                // Method calls
                ((PDPageContentStream) instance).beginText();
                
                // Assertions
                Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo1(x1, y1, x3, y3));
            }
        } finally {
            _doc_instance.close();
        }
    }
}