package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.contentstream.PDAbstractContentStream;

class PDAbstractContentStream_setMiterLimit_Test {

    @Test
    @DisplayName("Verify that setting a valid positive miter limit executes successfully without throwing an exception.")
    void setMiterLimit_validPositiveValue_noException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = 10.0f;

        // Method calls from plan
        instance.setMiterLimit(miterLimit);

        // Assertions from plan
        Assertions.assertDoesNotThrow(() -> instance.setMiterLimit(miterLimit));

        // Cleanup from plan
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("Verify that setting the miter limit to 0.0 throws an IllegalArgumentException.")
    void setMiterLimit_zeroValue_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = 0.0f;

        // Assertions from plan
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setMiterLimit(miterLimit));

        // Cleanup from plan
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("Verify that setting a negative miter limit throws an IllegalArgumentException.")
    void setMiterLimit_negativeValue_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = -1.0f;

        // Assertions from plan
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setMiterLimit(miterLimit));

        // Cleanup from plan
        instance.close();
        _doc_instance.close();
    }
}