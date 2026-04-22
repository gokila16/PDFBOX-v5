package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

class PDPageTree_insertBefore_Test {

    private PDPageTree pageTree;
    private PDPage existingPage;
    private PDPage newPage;

    @BeforeEach
    void setUp() {
        // Initialize the page tree and its parent dictionary
        pageTree = new PDPageTree();
        COSDictionary parentDict = new COSDictionary();
        pageTree.setCOSObject(parentDict); // Set the parent dictionary for the page tree

        existingPage = new PDPage();
        newPage = new PDPage();
        
        // Initialize the kids array in the parent dictionary
        COSArray kidsArray = new COSArray();
        parentDict.setItem(COSName.KIDS, kidsArray);
        
        // Add the existing page to the kids array
        kidsArray.add(existingPage.getCOSObject());
    }

    @Test
    void testInsertBefore_ValidInsertion() {
        // Act: Insert newPage before existingPage
        pageTree.insertBefore(newPage, existingPage);

        // Assert: Verify that newPage is now in the page tree before existingPage
        COSArray kids = pageTree.getCOSObject().getCOSDictionary(COSName.PARENT).getCOSArray(COSName.KIDS);
        assertEquals(2, kids.size(), "The number of pages in the tree should be 2 after insertion.");
        assertSame(newPage.getCOSObject(), kids.getObject(0), "The new page should be the first page in the kids array.");
        assertSame(existingPage.getCOSObject(), kids.getObject(1), "The existing page should be the second page in the kids array.");
    }

    @Test
    void testInsertBefore_OrphanPage_ThrowsException() {
        // Arrange: Create a new page that is not part of the page tree
        PDPage orphanPage = new PDPage();

        // Act & Assert: Attempt to insert the orphan page and expect an exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pageTree.insertBefore(orphanPage, existingPage);
        });
        assertEquals("attempted to insert before orphan page", exception.getMessage());
    }
}