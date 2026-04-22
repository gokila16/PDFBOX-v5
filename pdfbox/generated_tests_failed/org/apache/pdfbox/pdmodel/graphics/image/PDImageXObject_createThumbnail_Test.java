package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream; // Added import for OutputStream
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDImageXObject_createThumbnail_Test {

    @Test
    public void createThumbnailWithValidCOSStream() throws IOException {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        byte[] imageData = "This is some dummy image data for a thumbnail.".getBytes();
        InputStream inputStream = new ByteArrayInputStream(imageData);
        
        // Fix: The COSStream constructor does not directly accept an InputStream in this manner.
        // Instead, create an empty COSStream with the dictionary and then write data to its OutputStream.
        COSStream cosStream = new COSStream(cosDictionary);
        try (OutputStream os = cosStream.createOutputStream(null)) {
            os.write(imageData);
        }
        // The original inputStream is not directly used in the COSStream construction anymore,
        // but it's fine to keep its declaration as it was part of the original setup.

        // Method calls:
        PDImageXObject pdImageXObject = PDImageXObject.createThumbnail(cosStream);
        PDStream pdStream = pdImageXObject.getStream();
        byte[] actualImageData = pdStream.toByteArray();

        // Assertions:
        Assertions.assertNotNull(pdImageXObject);
        Assertions.assertNotNull(pdStream);
        Assertions.assertEquals(imageData.length, actualImageData.length);
        Assertions.assertTrue(Arrays.equals(imageData, actualImageData));
    }

    @Test
    public void createThumbnailWithNullCOSStream() throws Exception {
        // Setup:
        COSStream nullCosStream = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createThumbnail((COSStream) nullCosStream));
    }

    @Test
    public void createThumbnailWithEmptyCOSStream() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        byte[] emptyData = new byte[0];
        InputStream emptyInputStream = new ByteArrayInputStream(emptyData);
        
        // Fix: Similar to the first test, create an empty COSStream and write to its OutputStream.
        COSStream emptyCosStream = new COSStream(cosDictionary);
        try (OutputStream os = emptyCosStream.createOutputStream(null)) {
            os.write(emptyData);
        }

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> PDImageXObject.createThumbnail(emptyCosStream));
    }
}