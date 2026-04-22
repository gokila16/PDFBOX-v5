package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FDFDictionary_getEncoding_Test {

    private FDFDictionary fdfDictionary;

    @BeforeEach
    public void setUp() {
        fdfDictionary = new FDFDictionary();
    }

    @Test
    public void testGetEncoding_WhenEncodingIsPresent() {
        // Arrange
        // Assuming we can set the encoding directly for testing purposes
        fdfDictionary.setEncoding("UTF-8"); // Hypothetical method to set encoding

        // Act
        String actualEncoding = fdfDictionary.getEncoding();

        // Assert
        assertEquals("UTF-8", actualEncoding, "The encoding should match the expected value when it is present.");
    }

    @Test
    public void testGetEncoding_WhenEncodingIsNull() {
        // Arrange
        // Assuming the default behavior of getEncoding() returns "PDFDocEncoding" when no encoding is set

        // Act
        String actualEncoding = fdfDictionary.getEncoding();

        // Assert
        String expectedEncoding = "PDFDocEncoding"; // Assuming this is the default value
        assertEquals(expectedEncoding, actualEncoding, "The encoding should default to PDFDocEncoding when no encoding is provided.");
    }
}