package org.apache.pdfbox.multipdf;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Splitter_split_Test {

    @Test
    void splitDocumentWithSinglePage() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        // Method calls:
        Splitter instance = new Splitter();
        List<PDDocument> result = instance.split(document);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        PDDocument splitDoc = result.get(0);
        Assertions.assertNotNull(splitDoc);
        
        // Clean up (not explicitly in plan, but good practice for PDDocument)
        document.close();
        splitDoc.close();
    }

    @Test
    void splitDocumentWithMultiplePages() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage page1 = new PDPage();
        PDPage page2 = new PDPage();
        document.addPage(page1);
        document.addPage(page2);

        // Method calls:
        Splitter instance = new Splitter();
        List<PDDocument> result = instance.split(document);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        PDDocument splitDoc1 = result.get(0);
        Assertions.assertNotNull(splitDoc1);
        PDDocument splitDoc2 = result.get(1);
        Assertions.assertNotNull(splitDoc2);

        // Clean up (not explicitly in plan, but good practice for PDDocument)
        document.close();
        splitDoc1.close();
        splitDoc2.close();
    }

    @Test
    void splitEmptyDocument() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();

        // Method calls:
        Splitter instance = new Splitter();
        List<PDDocument> result = instance.split(document);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());

        // Clean up (not explicitly in plan, but good practice for PDDocument)
        document.close();
    }
}