package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSName;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSArray; // Added import for COSArray

public class PDStream_toByteArray_Test {

    @Test
    void toByteArrayReturnsCorrectBytesForSimpleStream() throws IOException {
        // Setup
        COSDocument cosDocument = new COSDocument();
        byte[] expectedBytes = "Hello, World!".getBytes();
        InputStream inputStream = new ByteArrayInputStream(expectedBytes);
        // The plan's setup uses COSStream, which PDStream wraps.
        // We create COSStream as per plan, then wrap it in PDStream to satisfy Rule 6.
        COSStream cosStream = new COSStream(cosDocument.getStreamCache()); // Fix: Use constructor with RandomAccessStreamCache from COSDocument
        try (OutputStream os = cosStream.createOutputStream()) {
            IOUtils.copy(inputStream, os); // Fix: Copy content from InputStream to COSStream's OutputStream
        }
        PDStream pdStream = new PDStream(cosStream);

        // Method calls
        byte[] resultBytes = pdStream.toByteArray();

        // Assertions
        Assertions.assertArrayEquals(expectedBytes, resultBytes);
        cosDocument.close(); // Clean up resources
    }

    @Test
    void toByteArrayReturnsEmptyBytesForEmptyStream() throws IOException {
        // Setup
        COSDocument cosDocument = new COSDocument();
        byte[] expectedBytes = new byte[0];
        InputStream inputStream = new ByteArrayInputStream(expectedBytes);
        // The plan's setup uses COSStream, which PDStream wraps.
        // We create COSStream as per plan, then wrap it in PDStream to satisfy Rule 6.
        COSStream cosStream = new COSStream(cosDocument.getStreamCache()); // Fix: Use constructor with RandomAccessStreamCache from COSDocument
        try (OutputStream os = cosStream.createOutputStream()) {
            IOUtils.copy(inputStream, os); // Fix: Copy content from InputStream to COSStream's OutputStream
        }
        PDStream pdStream = new PDStream(cosStream);

        // Method calls
        byte[] resultBytes = pdStream.toByteArray();

        // Assertions
        Assertions.assertArrayEquals(expectedBytes, resultBytes);
        Assertions.assertEquals(0, resultBytes.length);
        cosDocument.close(); // Clean up resources
    }

    @Test
    void toByteArrayThrowsIOExceptionWhenCreateInputStreamFails() throws IOException {
        // Setup
        COSDocument cosDocument = new COSDocument();
        // To simulate createInputStream() throwing an IOException, we create a COSStream
        // and set an invalid filter. This will cause the internal stream creation/decoding
        // logic to fail when toByteArray() is called.
        COSStream cosStream = new COSStream(cosDocument.getStreamCache()); // Fix: Use constructor with RandomAccessStreamCache from COSDocument
        // Fix: setFilters expects a COSArray, not a single COSName
        COSArray filters = new COSArray();
        filters.add(COSName.getPDFName("NonExistentFilter"));
        cosStream.setItem(COSName.FILTER, filters); // Fix: Use setItem to set the filter on the COSStream
        // Add some dummy data so the filter has something to process
        try (OutputStream os = cosStream.createOutputStream()) {
            os.write("dummy data".getBytes());
        }
        // Wrap the COSStream in PDStream to satisfy Rule 6.
        PDStream pdStream = new PDStream(cosStream);

        // Method calls and Assertions
        Assertions.assertThrows(IOException.class, () -> pdStream.toByteArray());
        cosDocument.close(); // Clean up resources
    }
}