package org.apache.pdfbox.multipdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PageExtractor_extract_Test {

    private PDDocument sourceDocument;
    private PageExtractor pageExtractor;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a sample PDDocument with 5 pages for testing
        sourceDocument = new PDDocument();
        for (int i = 0; i < 5; i++) {
            sourceDocument.addPage(new PDPage());
        }
    }

    @Test
    public void testExtract_ValidPageRange_ReturnsExtractedDocument() throws IOException {
        pageExtractor = new PageExtractor(sourceDocument, 2, 4); // Extract pages 2 to 4
        PDDocument extractedDocument = pageExtractor.extract();

        // Verify that the extracted document is not null
        assertNotNull(extractedDocument, "Extracted document should not be null");

        // Verify that the extracted document contains the correct number of pages
        assertEquals(3, extractedDocument.getNumberOfPages(), "Extracted document should contain 3 pages (2, 3, 4)");

        // Clean up
        extractedDocument.close();
    }

    @Test
    public void testExtract_EmptyPageRange_ReturnsEmptyDocument() throws IOException {
        pageExtractor = new PageExtractor(sourceDocument, 6, 7); // Invalid range, beyond the document
        PDDocument extractedDocument = pageExtractor.extract();

        // Verify that the extracted document is not null and is empty
        assertNotNull(extractedDocument, "Extracted document should not be null");
        assertEquals(0, extractedDocument.getNumberOfPages(), "Extracted document should be empty");
        
        // Clean up
        extractedDocument.close();
    }

    @Test
    public void testExtract_NegativeStartPage_ReturnsDocumentStartingAtPageOne() throws IOException {
        pageExtractor = new PageExtractor(sourceDocument, -1, 3); // Start page is negative
        PDDocument extractedDocument = pageExtractor.extract();

        // Verify that the extracted document contains the correct number of pages
        assertEquals(3, extractedDocument.getNumberOfPages(), "Extracted document should contain 3 pages (1, 2, 3)");

        // Clean up
        extractedDocument.close();
    }

    @Test
    public void testExtract_StartPageGreaterThanEndPage_ReturnsEmptyDocument() throws IOException {
        pageExtractor = new PageExtractor(sourceDocument, 4, 2); // Start page is greater than end page
        PDDocument extractedDocument = pageExtractor.extract();

        // Verify that the extracted document is not null and is empty
        assertNotNull(extractedDocument, "Extracted document should not be null");
        assertEquals(0, extractedDocument.getNumberOfPages(), "Extracted document should be empty");

        // Clean up
        extractedDocument.close();
    }

    @Test
    public void testExtract_EndPageExceedsDocumentPages_ReturnsDocumentWithAvailablePages() throws IOException {
        pageExtractor = new PageExtractor(sourceDocument, 3, 10); // End page exceeds the number of pages
        PDDocument extractedDocument = pageExtractor.extract();

        // Verify that the extracted document contains the correct number of pages
        assertEquals(3, extractedDocument.getNumberOfPages(), "Extracted document should contain 3 pages (3, 4, 5)");

        // Clean up
        extractedDocument.close();
    }
}