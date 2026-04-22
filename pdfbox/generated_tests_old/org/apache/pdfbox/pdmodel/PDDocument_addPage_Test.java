package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDDocument_addPage_Test {

    private PDDocument pdfDocument;
    private PDPage newPage;

    @BeforeEach
    void setUp() {
        pdfDocument = new PDDocument();
        newPage = new PDPage();
    }

    @Test
    void testAddPageSuccessfullyAddsPageToDocument() {
        // Act: Add the new page to the PDF document
        pdfDocument.addPage(newPage);

        // Assert: Verify that the page count is now 1 and the added page is the same as the newPage
        assertEquals(1, pdfDocument.getNumberOfPages(), "The document should contain exactly one page.");
        assertEquals(newPage, pdfDocument.getPages().get(0), "The added page should be the same as the newPage.");
    }
}