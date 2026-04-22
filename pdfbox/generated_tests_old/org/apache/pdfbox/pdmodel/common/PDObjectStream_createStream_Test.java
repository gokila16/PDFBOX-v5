package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDObjectStream_createStream_Test {

    @Test
    public void testCreateStream() throws Exception { // Declare IOException here
        // Arrange: Create a PDDocument instance
        PDDocument document = new PDDocument();

        try {
            // Act: Call the createStream method
            PDObjectStream objectStream = PDObjectStream.createStream(document);

            // Assert: Verify that the objectStream is not null
            assertNotNull(objectStream, "The created PDObjectStream should not be null.");

            // Assert: Verify that the COSObject type is set to OBJ_STM
            COSStream cosStream = objectStream.getCOSObject();
            assertEquals(COSName.OBJ_STM, cosStream.getItem(COSName.TYPE), "The COSObject type should be OBJ_STM.");
        } finally {
            // Clean up: Close the document to prevent resource leaks
            document.close();
        }
    }
}