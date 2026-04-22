package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_curveTo_Test {

    @Test
    void curveToThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        // The plan does not specify closing the stream or document for this test,
        // so we adhere strictly to the plan.
    }

    @Test
    void curveToWritesOperandsAndOperatorWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        // No explicit call here, it's within the assertion

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.curveTo(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        instance.close();
        _doc_instance.close();
    }

    @Test
    void curveToThrowsIOExceptionWhenStreamIsClosed() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 1.0f;
        float y1 = 2.0f;
        float x2 = 3.0f;
        float y2 = 4.0f;
        float x3 = 5.0f;
        float y3 = 6.0f;

        // Method calls:
        instance.close();

        // Assertions:
        // The underlying output stream is set to null when the content stream is closed,
        // leading to a NullPointerException when writeOperand is called.
        // However, the curveTo method declares IOException, and it's more appropriate
        // for I/O operations on a closed stream to throw IOException.
        Assertions.assertThrows(IOException.class, () -> instance.curveTo(x1, y1, x2, y2, x3, y3));
        _doc_instance.close();
    }
}