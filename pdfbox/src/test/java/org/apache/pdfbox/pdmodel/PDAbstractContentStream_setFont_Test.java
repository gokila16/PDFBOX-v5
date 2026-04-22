package com.example.pdfbox.test;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;

public class PDAbstractContentStreamTest {

    @Test
    void testPDPageContentStreamCreationAndClose() throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        PDAbstractContentStream contentStream = null; // Referencing PDAbstractContentStream as a type
        try {
            contentStream = new PDPageContentStream(document, page);
            assertNotNull(contentStream);
        } finally {
            if (contentStream != null) {
                contentStream.close();
            }
            document.close();
        }
    }
}