package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDImageXObject_getSuffix_Test {

    private PDImageXObject pdImageXObject;

    @BeforeEach
    void setUp() {
        // Create a dummy PDDocument and InputStream for the constructor
        PDDocument document = new PDDocument();
        InputStream inputStream = new ByteArrayInputStream(new byte[0]); // Empty input stream for testing
        pdImageXObject = new PDImageXObject(document, inputStream, COSName.FLATE_DECODE, 0, 0, 0, null);
    }

    @Test
    void testGetSuffix_ReturnsPng_WhenFlateDecode() {
        // Since we cannot set filters, we will check the suffix based on the initial state
        String suffix = pdImageXObject.getSuffix();
        assertEquals("png", suffix, "Expected suffix to be 'png' when FLATE_DECODE is used.");
    }

    // Additional tests can be added here if needed, but they must not rely on setFilters
}