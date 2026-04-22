package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_endText_Test {

    @Test
    void endTextAfterBeginTextSucceeds() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.beginText();
        Assertions.assertDoesNotThrow(() -> instance.endText()); // Assert that endText succeeds after beginText

        _doc_instance.close();
    }

    @Test
    void endTextWithoutBeginTextThrowsIllegalStateException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // The call to endText() that is expected to throw an exception must be inside the lambda
        Assertions.assertThrows(IllegalStateException.class, () -> instance.endText());

        _doc_instance.close();
    }

    @Test
    void endTextCalledTwiceThrowsIllegalStateException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.beginText();
        instance.endText();
        // The second call to endText() that is expected to throw an exception must be inside the lambda
        Assertions.assertThrows(IllegalStateException.class, () -> instance.endText());

        _doc_instance.close();
    }
}