package org.apache.pdfbox.cos;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.IllegalStateException;
import org.apache.pdfbox.io.RandomAccess;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessReadView;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class COSStream_createRawInputStream_Test {

    @Test
    @DisplayName("createRawInputStreamThrowsIfClosed")
    void createRawInputStreamThrowsIfClosed() throws Exception {
        // Scenario: Verify that calling createRawInputStream() on a closed COSStream object throws an IllegalStateException.
        // Covers branches: Branch 1 (IllegalStateException thrown)
        // Setup:
        COSStream cosStream = new COSStream();
        // Assume COSStream has a public close() method that sets its internal 'closed' state.
        cosStream.close();
        // Method calls:
        // cosStream.createRawInputStream()
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> cosStream.createRawInputStream());
    }

    @Test
    @DisplayName("createRawInputStreamThrowsIfWriting")
    void createRawInputStreamThrowsIfWriting() throws Exception {
        // Scenario: Verify that calling createRawInputStream() when the stream is in writing mode throws an IllegalStateException.
        // Covers branches: Branch 1 (No exception thrown), Branch 2 (isWriting is true)
        // Setup:
        COSStream cosStream = new COSStream();
        // Assume COSStream has a public createOutputStream() method that sets its internal 'isWriting' state to true.
        cosStream.createOutputStream();
        // Method calls:
        // cosStream.createRawInputStream()
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> cosStream.createRawInputStream());
    }

    @Test
    @DisplayName("createRawInputStreamThrowsIfNoDataWritten")
    void createRawInputStreamThrowsIfNoDataWritten() throws Exception {
        // Scenario: Verify that calling createRawInputStream() when no data has been written (i.e., both randomAccess and randomAccessReadView are null) throws an IOException.
        // Covers branches: Branch 1 (No exception thrown), Branch 2 (isWriting is false), Branch 3 (randomAccess is null), Branch 4 (randomAccessReadView is null)
        // Setup:
        COSStream cosStream = new COSStream(); // Default state: isWriting=false, randomAccess=null, randomAccessReadView=null
        // Method calls:
        // cosStream.createRawInputStream()
        // Assertions:
        IOException thrownException = Assertions.assertThrows(IOException.class, () -> cosStream.createRawInputStream());
        Assertions.assertEquals("Create InputStream called without data being written before to stream.", thrownException.getMessage());
    }

    @Test
    @DisplayName("createRawInputStreamReturnsFromRandomAccessReadView")
    void createRawInputStreamReturnsFromRandomAccessReadView() throws IOException {
        // Scenario: Verify that createRawInputStream() returns a RandomAccessInputStream wrapping randomAccessReadView when randomAccess is null and randomAccessReadView is not null.
        // Covers branches: Branch 1 (No exception thrown), Branch 2 (isWriting is false), Branch 3 (randomAccess is null), Branch 4 (randomAccessReadView is not null)
        // Setup:
        byte[] testData = "Hello RandomAccessReadView".getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(testData);
        RandomAccessReadBuffer buffer = new RandomAccessReadBuffer(bais);
        RandomAccessReadView randomAccessReadView = new RandomAccessReadView(buffer, 0, testData.length);
        // Assume COSStream has a public method to set its internal randomAccessReadView for testing.
        COSStream cosStream = new COSStream(randomAccessReadView);
        // Method calls:
        InputStream resultStream = cosStream.createRawInputStream();
        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof RandomAccessInputStream);
        // Verify content by reading from the stream
        byte[] readBytes = new byte[testData.length];
        int bytesRead = resultStream.read(readBytes);
        Assertions.assertEquals(testData.length, bytesRead);
        Assertions.assertArrayEquals(testData, readBytes);
        resultStream.close();
    }

    @Test
    @DisplayName("createRawInputStreamReturnsFromRandomAccess")
    void createRawInputStreamReturnsFromRandomAccess() throws IOException {
        // Scenario: Verify that createRawInputStream() returns a RandomAccessInputStream wrapping randomAccess when randomAccess is not null.
        // Covers branches: Branch 1 (No exception thrown), Branch 2 (isWriting is false), Branch 3 (randomAccess is not null), Branch 5 (return RandomAccessInputStream(randomAccess))
        // Setup:
        byte[] testData = "Hello RandomAccess".getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(testData);
        RandomAccessReadBuffer randomAccess = new RandomAccessReadBuffer(bais);
        // Assume COSStream has a public method to set its internal randomAccess for testing.
        COSStream cosStream = new COSStream(randomAccess);
        // Method calls:
        InputStream resultStream = cosStream.createRawInputStream();
        // Assertions:
        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream instanceof RandomAccessInputStream);
        // Verify content by reading from the stream
        byte[] readBytes = new byte[testData.length];
        int bytesRead = resultStream.read(readBytes);
        Assertions.assertEquals(testData.length, bytesRead);
        Assertions.assertArrayEquals(testData, readBytes);
        resultStream.close();
    }
}