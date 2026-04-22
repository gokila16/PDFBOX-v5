package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDocument_createCOSStream_1_Test {

    private COSDocument document = new COSDocument(); // Assuming COSDocument is a valid class

    @Test
    public void createCosStreamHappyPath() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        long startPosition = 0L;
        long streamLength = 100L;
        dictionary.setItem(COSName.getKey("Key"), new COSBase() {}); // Assuming COSBase is a valid object
        COSStream stream = document.createCOSStream(dictionary, startPosition, streamLength);
        Assertions.assertNotNull(stream);
        Assertions.assertEquals(streamLength, stream.getLength());
    }

    @Test
    public void createCosStreamWithEmptyDictionary() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        long startPosition = 0L;
        long streamLength = 100L;
        COSStream stream = document.createCOSStream(dictionary, startPosition, streamLength);
        Assertions.assertNotNull(stream);
        Assertions.assertEquals(streamLength, stream.getLength());
    }

    @Test
    public void createCosStreamThrowsIOException() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        long startPosition = -1L; // Invalid start position
        long streamLength = 100L;
        Assertions.assertThrows(IOException.class, () -> document.createCOSStream(dictionary, startPosition, streamLength));
    }
}