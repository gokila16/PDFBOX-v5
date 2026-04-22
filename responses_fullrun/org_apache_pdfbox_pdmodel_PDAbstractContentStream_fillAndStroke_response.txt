package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;

public class PDAbstractContentStream_fillAndStroke_Test {

    @Test
    void fillAndStroke_success() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        Assertions.assertDoesNotThrow(() -> instance.fillAndStroke());
        instance.close();
        _doc_instance.close();
    }

    @Test
    void fillAndStroke_illegalStateExceptionInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.fillAndStroke());
        instance.endText();
        instance.close();
        _doc_instance.close();
    }
}