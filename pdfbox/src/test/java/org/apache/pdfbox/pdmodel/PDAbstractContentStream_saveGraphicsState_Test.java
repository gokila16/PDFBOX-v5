package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.IOException;

public class PDAbstractContentStream_saveGraphicsState_Test {

    @Test
    public void testPDPageContentStreamCreationAndClose() throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        PDAbstractContentStream contentStream = null;
        try {
            contentStream = new PDPageContentStream(document, page);
            assertNotNull(contentStream);

            // Test the saveGraphicsState method
            // The method is void and writes to an internal stream.
            // The most direct test without violating constraints is to ensure it doesn't throw an exception
            // when called in a valid state (not in text mode).
            assertDoesNotThrow(() -> contentStream.saveGraphicsState());

        } finally {
            if (contentStream != null) {
                contentStream.close();
            }
            document.close();
        }
    }
}