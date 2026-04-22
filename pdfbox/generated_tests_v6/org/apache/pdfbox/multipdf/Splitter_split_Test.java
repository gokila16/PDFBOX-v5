package org.apache.pdfbox.multipdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Splitter_split_Test {

    @Test
    public void splitHappyPathTest() throws IOException {
        PDDocument document = new PDDocument();
        document.addPage(new PDPage()); // Add a page to the document to ensure it's not empty
        org.apache.pdfbox.multipdf.Splitter splitter = new org.apache.pdfbox.multipdf.Splitter();
        List<PDDocument> splitted = splitter.split(document);
        Assertions.assertNotNull(splitted);
        Assertions.assertFalse(splitted.isEmpty());
    }

    @Test
    public void splitEmptyDocumentTest() throws IOException {
        PDDocument document = new PDDocument(); // Assume this document has no pages
        org.apache.pdfbox.multipdf.Splitter splitter = new org.apache.pdfbox.multipdf.Splitter();
        List<PDDocument> splitted = splitter.split(document);
        Assertions.assertNotNull(splitted);
        Assertions.assertTrue(splitted.isEmpty());
    }

    @Test
    public void splitNullDocumentTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            org.apache.pdfbox.multipdf.Splitter splitter = new org.apache.pdfbox.multipdf.Splitter();
            splitter.split(null);
        });
    }
}