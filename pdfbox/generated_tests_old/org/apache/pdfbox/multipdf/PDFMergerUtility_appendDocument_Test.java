package org.apache.pdfbox.multipdf;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.Test;

import java.io.IOException;

import static org.junit.Assert.assertEquals;

public class PDFMergerUtility_appendDocument_Test {

    @Test
    public void testAppendDocument() throws IOException {
        // Create a destination document
        PDDocument destination = new PDDocument();
        // Create a source document with one page
        PDDocument source = new PDDocument();
        source.addPage(new PDPage());

        // Append the source document to the destination document
        appendDocument(destination, source);

        // Verify that the destination document now has one page
        assertEquals(1, destination.getNumberOfPages());

        // Clean up
        destination.close();
        source.close();
    }

    public void appendDocument(PDDocument destination, PDDocument source) throws IOException {
        // This is a placeholder for the actual implementation
        for (PDPage page : source.getPages()) {
            destination.addPage(page);
        }
    }
}