package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

class PDPageTree_insertAfter_Test {

    private PDPageTree pageTree;
    private PDPage firstPage;
    private PDPage secondPage;
    private PDPage newPage;

    @BeforeEach
    void setUp() {
        // Initialize the page tree and pages for testing
        pageTree = new PDPageTree();
        firstPage = new PDPage();
        secondPage = new PDPage();
        newPage = new PDPage();

        // Add first and second pages to the page tree
        pageTree.add(firstPage);
        pageTree.add(secondPage);
    }

    @Test
    void testInsertAfter_ValidInsertion() {
        // Act: Insert newPage after firstPage
        pageTree.insertAfter(newPage, firstPage);

        // Assert: Verify that newPage is inserted after firstPage
        COSArray kids = pageTree.getCOSObject().getCOSDictionary(COSName.PARENT, COSName.P).getCOSArray(COSName.KIDS);
        assertNotNull(kids, "Kids array should not be null.");
        assertEquals(3, kids.size(), "The number of pages should be 3 after insertion.");
        assertEquals(newPage.getCOSObject(), kids.getObject(2), "The new page should be the third page in the kids array.");
    }

    @Test
    void testInsertAfter_OrphanPageThrowsException() {
        // Create an orphan page (not part of the page tree)
        PDPage orphanPage = new PDPage();

        // Act & Assert: Attempting to insert an orphan page should throw an exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pageTree.insertAfter(orphanPage, firstPage);
        });
        assertEquals("attempted to insert before orphan page", exception.getMessage());
    }
}