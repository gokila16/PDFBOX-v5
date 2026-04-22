package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_curveTo_Test {

    @Test
    @DisplayName("Verifies that curveTo successfully appends a cubic Bézier curve when not in text mode.")
    void curveToAppendsCubicBezierToPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 10.0f;
        float y1 = 20.0f;
        float x2 = 30.0f;
        float y2 = 40.0f;
        float x3 = 50.0f;
        float y3 = 60.0f;

        // Method calls as per plan
        instance.curveTo(x1, y1, x2, y2, x3, y3);

        // Assertions as per plan
        Assertions.assertDoesNotThrow(() -> instance.curveTo(x1, y1, x2, y2, x3, y3));
        
        // Remaining method calls for cleanup as per plan
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("Verifies that curveTo throws an IllegalStateException when called within a text block.")
    void curveToThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 10.0f;
        float y1 = 20.0f;
        float x2 = 30.0f;
        float y2 = 40.0f;
        float x3 = 50.0f;
        float y3 = 60.0f;
        instance.beginText();

        // Method calls and Assertions as per plan
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo(x1, y1, x2, y2, x3, y3));
        
        // Remaining method calls for cleanup as per plan
        instance.endText();
        instance.close();
        _doc_instance.close();
    }
}