package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDAbstractContentStream_endText_Test {

    @Test
    public void endTextSuccessfully() throws IOException {
        // Setup:
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream contentStream = new PDPageContentStream(doc, page);
        contentStream.beginText();

        // Method calls:
        contentStream.endText();
        doc.close();

        // Assertions:
        // No exception is thrown, which is verified by the test completing successfully.
    }

    @Test
    public void endTextThrowsIllegalStateExceptionWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream contentStream = new PDPageContentStream(doc, page);

        // Method calls:
        IllegalStateException thrown = assertThrows(IllegalStateException.class, () -> contentStream.endText());
        doc.close();

        // Assertions:
        assertEquals("Error: You must call beginText() before calling endText.", thrown.getMessage());
    }

    @Test
    public void endTextThrowsIllegalStateExceptionWhenCalledTwice() throws IOException {
        // Setup:
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream contentStream = new PDPageContentStream(doc, page);
        contentStream.beginText();
        contentStream.endText();

        // Method calls:
        IllegalStateException thrown = assertThrows(IllegalStateException.class, () -> contentStream.endText());
        doc.close();

        // Assertions:
        assertEquals("Error: You must call beginText() before calling endText.", thrown.getMessage());
    }
}