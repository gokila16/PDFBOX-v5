package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDPageTree_indexOf_Test {

    @Test
    public void testIndexOfPageExists() throws Exception {
        PDPage page = new PDPage(); // Create a valid PDPage object
        PDPageTree pages = new PDPageTree(); // Create a PDPageTree object
        pages.add(page); // Add the page to the PDPageTree
        int expectedIndex = 0; // Set this to the known index of the page
        int index = pages.indexOf(page);
        Assertions.assertEquals(expectedIndex, index);
    }

    @Test
    public void testIndexOfPageDoesNotExist() throws Exception {
        PDPage page = new PDPage(); // Create a valid PDPage object that is not in the tree
        PDPageTree pages = new PDPageTree(); // Create a PDPageTree object that does not contain the page
        int index = pages.indexOf(page);
        Assertions.assertEquals(-1, index);
    }

    @Test
    public void testIndexOfNullPage() throws Exception {
        PDPageTree pages = new PDPageTree(); // Create a valid PDPageTree object
        Assertions.assertThrows(NullPointerException.class, () -> pages.indexOf(null));
    }
}