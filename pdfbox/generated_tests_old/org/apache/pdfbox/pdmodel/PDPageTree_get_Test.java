package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDPageTree_get_Test {

    private PDPageTree pdPageTree;
    private PDDocument pdDocument;

    @BeforeEach
    public void setUp() {
        // Create a new PDDocument
        pdDocument = new PDDocument();
        pdPageTree = pdDocument.getPages(); // Get the PDPageTree from the PDDocument
        
        // Add pages to the PDPageTree
        pdPageTree.add(new PDPage());
        pdPageTree.add(new PDPage());
    }

    @Test
    public void testGetPageAtValidIndex() {
        // Given a valid index
        int validIndex = 0;

        // When getting the page at the valid index
        PDPage retrievedPage = pdPageTree.get(validIndex);

        // Then the retrieved page should not be null and should be a PDPage instance
        assertNotNull(retrievedPage, "The retrieved page should not be null.");
        assertTrue(retrievedPage instanceof PDPage, "The retrieved object should be an instance of PDPage.");
    }

    @Test
    public void testGetPageAtInvalidIndex() {
        // Given an invalid index (greater than the number of pages)
        int invalidIndex = 2; // Assuming we only have 2 pages (0 and 1)

        // When getting the page at the invalid index, then it should throw IndexOutOfBoundsException
        assertThrows(IndexOutOfBoundsException.class, () -> {
            pdPageTree.get(invalidIndex);
        }, "Expected IndexOutOfBoundsException for index greater than page count.");
    }

    @Test
    public void testGetPageAtNegativeIndex() {
        // Given a negative index
        int negativeIndex = -1;

        // When getting the page at the negative index, then it should throw IndexOutOfBoundsException
        assertThrows(IndexOutOfBoundsException.class, () -> {
            pdPageTree.get(negativeIndex);
        }, "Expected IndexOutOfBoundsException for negative index.");
    }
}