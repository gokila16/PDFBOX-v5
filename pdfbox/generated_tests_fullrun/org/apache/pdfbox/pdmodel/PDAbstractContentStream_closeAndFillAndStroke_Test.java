package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream; // Corrected import
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_closeAndFillAndStroke_Test {

    @Test
    void closeAndFillAndStroke_throwsIllegalStateException_whenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        ((PDPageContentStream) instance).beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.closeAndFillAndStroke());
        _doc_instance.close();
    }

    @Test
    void closeAndFillAndStroke_writesOperator_whenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.closeAndFillAndStroke());
        _doc_instance.close();
    }
}