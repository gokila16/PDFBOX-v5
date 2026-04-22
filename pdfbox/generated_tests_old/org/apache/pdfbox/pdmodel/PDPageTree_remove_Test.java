package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.PDPageTree;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDPageTree_remove_Test {

    private PDPageTree pageTree;
    private PDPage firstPage;
    private PDPage secondPage;

    @BeforeEach
    void setUp() {
        pageTree = new PDPageTree();
        firstPage = new PDPage();
        secondPage = new PDPage();
        
        // Adding pages to the page tree
        pageTree.add(firstPage);
        pageTree.add(secondPage);
    }

    @Test
    void testRemovePageAtIndexZero() {
        // Ensure the page tree has two pages before removal
        assertEquals(2, pageTree.getCount(), "Page tree should initially contain 2 pages.");

        // Remove the first page (index 0)
        pageTree.remove(0);

        // Verify that the page tree now contains only one page
        assertEquals(1, pageTree.getCount(), "Page tree should contain 1 page after removal.");
        
        // Verify that the remaining page is the second page
        assertSame(secondPage, pageTree.get(0), "The remaining page should be the second page.");
    }

    @Test
    void testRemovePageAtIndexOne() {
        // Ensure the page tree has two pages before removal
        assertEquals(2, pageTree.getCount(), "Page tree should initially contain 2 pages.");

        // Remove the second page (index 1)
        pageTree.remove(1);

        // Verify that the page tree now contains only one page
        assertEquals(1, pageTree.getCount(), "Page tree should contain 1 page after removal.");
        
        // Verify that the remaining page is the first page
        assertSame(firstPage, pageTree.get(0), "The remaining page should be the first page.");
    }

    @Test
    void testRemovePageAtInvalidIndex() {
        // Attempt to remove a page at an invalid index (e.g., index 2)
        Exception exception = assertThrows(IndexOutOfBoundsException.class, () -> {
            pageTree.remove(2);
        });

        // Verify that the exception message is as expected
        assertEquals("Index: 2, Size: 2", exception.getMessage());
    }
}