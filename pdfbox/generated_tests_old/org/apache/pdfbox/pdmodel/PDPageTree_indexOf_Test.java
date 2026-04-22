package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPageTree_indexOf_Test {

    private PDPageTree pdPageTree;
    private PDPage existingPage;
    private PDPage nonExistingPage;

    @BeforeEach
    void setUp() {
        pdPageTree = new PDPageTree();
        existingPage = new PDPage(); // Create an existing page
        nonExistingPage = new PDPage(); // Create a non-existing page

        // Since we cannot add pages, we will not add any pages to the tree
    }

    @Test
    void testIndexOf_existingPage_returnsNegativeOne() {
        int expectedIndex = -1; // Since no pages are added, it should return -1
        int actualIndex = pdPageTree.indexOf(existingPage);
        assertEquals(expectedIndex, actualIndex, "The index of the existing page should be -1.");
    }

    @Test
    void testIndexOf_nonExistingPage_returnsNegativeOne() {
        int expectedIndex = -1; // nonExistingPage was not added
        int actualIndex = pdPageTree.indexOf(nonExistingPage);
        assertEquals(expectedIndex, actualIndex, "The index of a non-existing page should be -1.");
    }

    @Test
    void testIndexOf_emptyTree_returnsNegativeOne() {
        PDPage anotherPage = new PDPage(); // Create another page
        int expectedIndex = -1; // Since no pages are added, it should return -1
        int actualIndex = pdPageTree.indexOf(anotherPage);
        assertEquals(expectedIndex, actualIndex, "The index of a page in an empty tree should be -1.");
    }
}