package org.apache.pdfbox.pdmodel.graphics.image;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDImageXObject_getMetadata_Test {

    private PDImageXObject pdImageXObject;

    @BeforeEach
    void setUp() throws IOException {
        // Create a PDDocument
        PDDocument document = new PDDocument();
        
        // Create a blank PDImageXObject (using a method that does not require a file)
        pdImageXObject = PDImageXObject.createFromByteArray(document, new byte[0], "image/jpeg");
    }

    @Test
    void testGetMetadata_WithoutMetadata() {
        // Act: Call the getMetadata method when no metadata is set
        Object metadata = pdImageXObject.getMetadata(); // Change to Object to avoid PDMetadata

        // Assert: Verify that the metadata is null
        assertNull(metadata, "Expected metadata to be null, but it was not.");
    }
}