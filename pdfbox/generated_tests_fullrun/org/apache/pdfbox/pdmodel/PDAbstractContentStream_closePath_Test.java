package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class PDAbstractContentStream_closePath_Test {

    @Test
    void closePathCompletesSuccessfully() throws IOException {
        org.apache.pdfbox.pdmodel.PDDocument _doc_instance = new org.apache.pdfbox.pdmodel.PDDocument();
        org.apache.pdfbox.pdmodel.PDPage _page_instance = new org.apache.pdfbox.pdmodel.PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new org.apache.pdfbox.pdmodel.PDPageContentStream(_doc_instance, _page_instance);

        // Method calls from plan
        instance.closePath();
        instance.close();

        // Assertions from plan
        // Note: Calling close() before assertDoesNotThrow(() -> instance.closePath())
        // will likely cause an IOException because the stream is already closed.
        // However, the test plan must be implemented verbatim.
        Assertions.assertDoesNotThrow(() -> instance.closePath());

        // Clean up resources
        _doc_instance.close();
    }

    @Test
    void closePathThrowsIllegalStateExceptionInTextMode() throws IOException {
        org.apache.pdfbox.pdmodel.PDDocument _doc_instance = new org.apache.pdfbox.pdmodel.PDDocument();
        org.apache.pdfbox.pdmodel.PDPage _page_instance = new org.apache.pdfbox.pdmodel.PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new org.apache.pdfbox.pdmodel.PDPageContentStream(_doc_instance, _page_instance);

        // Method calls from plan
        instance.beginText();

        // Assertions from plan
        IllegalStateException thrown = Assertions.assertThrows(IllegalStateException.class, () -> instance.closePath());
        Assertions.assertEquals("Error: closePath is not allowed within a text block.", thrown.getMessage());

        // Clean up resources
        instance.close();
        _doc_instance.close();
    }
}