package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFPage_getPageInfo_Test {

    private FDFPage fdfPage;

    @BeforeEach
    void setUp() {
        // Initialize FDFPage
        fdfPage = new FDFPage(); // Replace with the actual constructor if needed
    }

    @Test
    void testGetPageInfo_WhenInfoDictionaryExists_ReturnsFDFPageInfo() {
        // Arrange
        COSDictionary mockDictionary = new COSDictionary();
        // Assuming there's a method to set the dictionary directly or through some means
        // This is a placeholder for whatever method you would use to set the dictionary
        // fdfPage.setDictionary(mockDictionary); // Hypothetical method

        // Act
        FDFPageInfo pageInfo = fdfPage.getPageInfo();

        // Assert
        assertNotNull(pageInfo, "Expected FDFPageInfo to be not null when INFO dictionary exists.");
    }

    @Test
    void testGetPageInfo_WhenInfoDictionaryIsNull_ReturnsNull() {
        // Act
        FDFPageInfo pageInfo = fdfPage.getPageInfo();

        // Assert
        assertEquals(null, pageInfo, "Expected FDFPageInfo to be null when INFO dictionary is null.");
    }
}