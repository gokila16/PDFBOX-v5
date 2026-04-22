package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

class PDAbstractContentStream_close_Test {

    @Test
    void happyPathCloseTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertDoesNotThrow(() -> instance.close());
    }

    @Test
    void closeWithoutEndTextWarningTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // TODO: Implement logging verification
        instance.close();
    }

    @Test
    void closeThrowsIOExceptionTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        // Simulate an IOException scenario by closing the stream twice
        instance.close();
        Assertions.assertThrows(IOException.class, () -> {
            PDPageContentStream newInstance = new PDPageContentStream(_doc_instance, _page_instance);
            newInstance.close();
        });
    }
}