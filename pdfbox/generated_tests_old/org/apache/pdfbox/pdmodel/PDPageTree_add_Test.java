package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageTree_add_Test {

    private PDPageTree pageTree;
    private COSDictionary rootDictionary;

    @BeforeEach
    void setUp() {
        // Initialize the page tree and root dictionary
        rootDictionary = new COSDictionary();
        rootDictionary.setItem(COSName.KIDS, new COSArray());
        rootDictionary.setInt(COSName.COUNT, 0); // Initialize COUNT to 0
        pageTree = new PDPageTree(rootDictionary);
    }

    @Test
    void testAddPageIncrementsCountAndAddsToKids() {
        // Create a new page
        PDPage newPage = new PDPage();
        
        // Add the page to the page tree
        pageTree.add(newPage);

        // Verify that the page has been added to the kids array of the root
        COSArray kidsArray = rootDictionary.getCOSArray(COSName.KIDS);
        assertEquals(1, kidsArray.size(), "The kids array should contain one page after addition.");

        // Verify that the parent of the new page is set correctly
        COSDictionary pageDictionary = newPage.getCOSObject();
        assertEquals(rootDictionary, pageDictionary.getItem(COSName.PARENT), "The parent of the new page should be the root dictionary.");

        // Verify that the count in the root dictionary is updated
        assertEquals(1, rootDictionary.getInt(COSName.COUNT), "The count in the root dictionary should be incremented to 1.");
    }
}