package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument; // Import PDDocument
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PDImageXObject_getImage_Test {

    private PDImageXObject pdImageXObject;

    @BeforeEach
    void setUp() throws IOException {
        // Create a dummy image input stream for testing
        byte[] imageData = new byte[100 * 100 * 3]; // Example: 100x100 RGB image
        ByteArrayInputStream inputStream = new ByteArrayInputStream(imageData);
        
        // Initialize the PDImageXObject with a valid constructor
        try (PDDocument document = PDDocument.load(new ByteArrayInputStream(new byte[0]))) {
            pdImageXObject = PDImageXObject.createFromStream(document, inputStream);
        }
    }

    @Test
    void testGetImageWithValidRegionAndSubsampling() throws IOException {
        // Define a region and subsampling value
        Rectangle region = new Rectangle(0, 0, 100, 100);
        int subsampling = 1;

        // Call the method under test
        BufferedImage resultImage = pdImageXObject.getImage(region, subsampling);

        // Verify that the result is not null
        assertNotNull(resultImage, "The resulting image should not be null.");

        // Verify that the resulting image has the expected dimensions
        assertEquals(100, resultImage.getWidth(), "The width of the resulting image should be 100 pixels.");
        assertEquals(100, resultImage.getHeight(), "The height of the resulting image should be 100 pixels.");
    }

    @Test
    void testGetImageWithNullRegionAndSubsampling() throws IOException {
        // Define a null region and a subsampling value
        Rectangle region = null;
        int subsampling = 1;

        // Call the method under test
        BufferedImage resultImage = pdImageXObject.getImage(region, subsampling);

        // Verify that the result is not null
        assertNotNull(resultImage, "The resulting image should not be null.");
    }

    @Test
    void testGetImageWithHigherSubsampling() throws IOException {
        // Define a region and a higher subsampling value
        Rectangle region = new Rectangle(0, 0, 200, 200);
        int subsampling = 2;

        // Call the method under test
        BufferedImage resultImage = pdImageXObject.getImage(region, subsampling);

        // Verify that the result is not null
        assertNotNull(resultImage, "The resulting image should not be null.");

        // Verify that the resulting image has the expected dimensions
        assertEquals(200, resultImage.getWidth(), "The width of the resulting image should be 200 pixels.");
        assertEquals(200, resultImage.getHeight(), "The height of the resulting image should be 200 pixels.");
    }
}