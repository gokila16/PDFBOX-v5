package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class FDFDictionary_getPages_Test {

    private FDFDictionary fdfDictionary;

    @BeforeEach
    void setUp() {
        // Create a new FDFDictionary instance
        fdfDictionary = new FDFDictionary();
        
        // Create a COSArray and add mock COSDictionary objects to it
        COSArray pageArray = new COSArray();
        pageArray.add(new COSDictionary());
        pageArray.add(new COSDictionary());
        
        // Directly set the COSArray in the underlying COSDictionary
        COSDictionary dict = fdfDictionary.getCOSObject();
        dict.setItem(COSName.PAGES, pageArray);
    }

    @Test
    void testGetPages_ReturnsCorrectNumberOfPages() {
        // Act
        List<FDFPage> pages = fdfDictionary.getPages();

        // Assert
        assertNotNull(pages, "The list of FDF pages should not be null.");
        assertEquals(2, pages.size(), "The number of FDF pages should be 2.");
    }

    @Test
    void testGetPages_ReturnsEmptyListWhenNoPages() {
        // Arrange
        COSDictionary dict = fdfDictionary.getCOSObject();
        dict.setItem(COSName.PAGES, new COSArray()); // Set empty page array

        // Act
        List<FDFPage> pages = fdfDictionary.getPages();

        // Assert
        assertNotNull(pages, "The list of FDF pages should not be null.");
        assertEquals(0, pages.size(), "The number of FDF pages should be 0.");
    }

    @Test
    void testGetPages_ReturnsNullWhenPageArrayIsNull() {
        // Arrange
        COSDictionary dict = fdfDictionary.getCOSObject();
        dict.setItem(COSName.PAGES, null); // Set page array to null

        // Act
        List<FDFPage> pages = fdfDictionary.getPages();

        // Assert
        assertEquals(null, pages, "The list of FDF pages should be null when the page array is null.");
    }
}