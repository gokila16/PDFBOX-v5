package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

class PDAbstractContentStream_beginText_Test {

    @Test
    void beginTextInitialCallSuccess() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.beginText();

        // Assertions:
        // Assertions.assertThrows(IllegalStateException.class, () -> instance.beginText()) is used to indirectly verify that the first call to beginText() completed successfully and set the inTextMode flag to true.
        Assertions.assertThrows(IllegalStateException.class, () -> instance.beginText());

        // Clean up resources
        _doc_instance.close();
    }

    @Test
    void beginTextThrowsIllegalStateExceptionOnNestedCall() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText(); // This call sets `inTextMode` to true, preparing for the nested call.

        // Method calls:
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.beginText());

        // Clean up resources
        _doc_instance.close();
    }
}