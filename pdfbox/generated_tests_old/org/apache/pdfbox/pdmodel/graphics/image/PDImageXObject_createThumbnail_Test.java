package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject_createThumbnail_Test;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

public class PDImageXObject_createThumbnail_Test {

    @Test
    public void testCreateThumbnail_WithValidCOSStream_ReturnsPDImageXObject() throws IOException {
        // Arrange: Create a mock COSStream to simulate a valid input
        COSStream mockCosStream = mock(COSStream.class);

        // Act: Call the createThumbnail method with the mock COSStream
        PDImageXObject resultImageXObject = PDImageXObject.createThumbnail(mockCosStream);

        // Assert: Verify that the result is not null, indicating a successful creation of PDImageXObject
        assertNotNull(resultImageXObject, "The PDImageXObject should not be null when a valid COSStream is provided.");
    }
}