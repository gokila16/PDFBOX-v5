package org.apache.pdfbox.cos;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.IOUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSStream_createRawOutputStream_Test
{
    @Test
    void createRawOutputStream_successFirstCallNullRandomAccess() throws IOException
    {
        // Setup:
        COSStream cosStream = new COSStream();
        byte[] testData = "Hello PDFBox".getBytes();

        // Method calls:
        OutputStream outputStream = cosStream.createRawOutputStream();
        outputStream.write(testData, 0, testData.length);
        outputStream.close();
        InputStream inputStream = cosStream.createInputStream();
        byte[] readData = IOUtils.toByteArray(inputStream);
        inputStream.close();
        long length = cosStream.getLength();

        // Assertions:
        Assertions.assertNotNull(outputStream);
        Assertions.assertArrayEquals(testData, readData);
        Assertions.assertEquals(testData.length, length);
    }

    @Test
    void createRawOutputStream_throwsIllegalStateExceptionWhenAlreadyWriting() throws IOException
    {
        // Setup:
        COSStream cosStream = new COSStream();
        OutputStream firstOutputStream = cosStream.createRawOutputStream();

        // Method calls:
        Assertions.assertThrows(IllegalStateException.class, () -> cosStream.createRawOutputStream());
        firstOutputStream.close(); // Clean up the first stream to avoid resource leaks

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> cosStream.createRawOutputStream());
    }

    @Test
    void createRawOutputStream_successSubsequentCallClearsRandomAccess() throws IOException
    {
        // Setup:
        COSStream cosStream = new COSStream();
        byte[] initialData = "Initial data".getBytes();
        byte[] newData = "New data".getBytes();
        OutputStream initialOutputStream = cosStream.createRawOutputStream();
        initialOutputStream.write(initialData, 0, initialData.length);
        initialOutputStream.close();

        // Method calls:
        OutputStream newOutputStream = cosStream.createRawOutputStream();
        newOutputStream.write(newData, 0, newData.length);
        newOutputStream.close();
        InputStream inputStream = cosStream.createInputStream();
        byte[] readData = IOUtils.toByteArray(inputStream);
        inputStream.close();
        long length = cosStream.getLength();

        // Assertions:
        Assertions.assertNotNull(newOutputStream);
        Assertions.assertArrayEquals(newData, readData);
        Assertions.assertEquals(newData.length, length);
    }

    @Test
    void createRawOutputStream_throwsIOExceptionWhenCOSStreamIsClosed() throws IOException
    {
        // Setup:
        COSStream cosStream = new COSStream();
        cosStream.close();

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> cosStream.createRawOutputStream());

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> cosStream.createRawOutputStream());
    }
}