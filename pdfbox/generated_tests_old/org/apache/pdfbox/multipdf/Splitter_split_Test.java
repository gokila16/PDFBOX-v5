package org.apache.pdfbox.multipdf;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage; // Import PDPage
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Splitter_split_Test {

    @Test
    public void testSplitMethodProducesExpectedNumberOfDocuments() throws IOException {
        // Arrange: Create a sample PDDocument with multiple pages
        PDDocument sourceDocument = new PDDocument();
        // Adding pages to the document
        sourceDocument.addPage(new PDPage());
        sourceDocument.addPage(new PDPage());
        sourceDocument.addPage(new PDPage());

        // Create an instance of the class that contains the split method
        Splitter splitter = new Splitter();

        // Act: Call the split method
        List<PDDocument> splitDocuments = splitter.split(sourceDocument);

        // Assert: Verify that the number of split documents matches the number of pages
        assertEquals(3, splitDocuments.size(), "The number of split documents should match the number of pages in the source document.");

        // Clean up: Close the documents to prevent resource leaks
        for (PDDocument doc : splitDocuments) {
            doc.close();
        }
        sourceDocument.close();
    }
}