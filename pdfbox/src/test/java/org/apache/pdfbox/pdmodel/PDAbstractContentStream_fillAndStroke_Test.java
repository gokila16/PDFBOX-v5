package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_fillAndStroke_Test {

    @Test
    void fillAndStroke_whenNotInTextMode_doesNotThrowException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        try {
            Assertions.assertDoesNotThrow(() -> instance.fillAndStroke());
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void fillAndStroke_whenInTextMode_throwsIllegalStateException() {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        try {
            instance.beginText();
            Assertions.assertThrows(IllegalStateException.class, () -> instance.fillAndStroke());
            instance.endText(); // This might not be reached if assertThrows passes, but it's part of the plan's cleanup.
        } catch (IOException e) {
            // This catch block is necessary because beginText() and endText() can throw IOException,
            // and the test method does not declare it as per rule 12 (assertThrows is used).
            // If an IOException occurs here, the test will fail.
            Assertions.fail("Unexpected IOException during test setup or cleanup: " + e.getMessage());
        } finally {
            try {
                instance.close();
            } catch (IOException e) {
                Assertions.fail("Failed to close content stream: " + e.getMessage());
            }
            try {
                _doc_instance.close();
            } catch (IOException e) {
                Assertions.fail("Failed to close document: " + e.getMessage());
            }
        }
    }
}